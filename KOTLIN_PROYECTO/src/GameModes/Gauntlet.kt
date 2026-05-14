package GameModes

import Characters.Subclasses.Monster
import Equipment.*
import GameDataManagement.CombatLogManager
import GameMap.Dungeon
import Combat.Combat
import Characters.Character
import java.io.BufferedReader
import java.io.File
import java.io.FileReader
import java.io.IOException
import java.util.ArrayList
import java.util.HashSet

/**
 * Clase Gauntlet.
 * Modo donde el grupo debe superar 10 combates seguidos.
 * Cada combate da recompensas que los jugadores pueden equipar.
 */
class Gauntlet {

    /** Mazmorra cargada desde archivo. */
    private var dungeon: Dungeon? = null

    /** Grupo de jugadores. */
    private var playerParty: ArrayList<Character> = ArrayList()

    /**
     * Inicia el Gauntlet cargando la mazmorra y el grupo.
     */
    @Throws(IOException::class)
    fun initGauntlet(dungeonFile: File, players: ArrayList<Character>) {
        loadDungeon(dungeonFile)
        setPlayerParty(players)
    }

    /**
     * Ejecuta los 10 combates del Gauntlet.
     * Termina antes si el grupo muere.
     */
    fun playGauntlet() {
        var remainingCombats = 10

        while (remainingCombats > 0 && playerParty.isNotEmpty()) {

            val combatPrize =
                Combat.groupCombat(playerParty, dungeon!!.randomFight())

            // Si el grupo sigue vivo, intenta equipar las recompensas
            if (playerParty.isNotEmpty()) {
                for (equip in combatPrize) {
                    var indexOfPlayer = 0

                    // Evita errores si nadie puede equiparlo
                    while (indexOfPlayer < playerParty.size &&
                        !equipPrize(playerParty[indexOfPlayer], equip)
                    ) {
                        indexOfPlayer++
                    }
                }
            }

            remainingCombats--
        }

        // Mensaje final
        if (playerParty.isNotEmpty())
            CombatLogManager.out("Congratulations! You defeated the gauntlet and triumphed over your quest!")
        else
            CombatLogManager.out("The adventurers died an ignominious death...")
    }

    /**
     * Carga la mazmorra desde un archivo.
     * Primera línea: nombre y nivel.
     * Resto: monstruos.
     */
    @Throws(IOException::class)
    private fun loadDungeon(dungeonFile: File) {
        val dungeonName: String
        val dungeonLevel: Int

        if (dungeonFile.exists() && dungeonFile.canRead()) {

            BufferedReader(FileReader(dungeonFile)).use { br ->
                var line = br.readLine()
                val split = line.split(",")

                dungeonName = split[0]
                dungeonLevel = split[1].trim().toInt()

                val monsterList = HashSet<Monster>()

                // Carga cada monstruo
                while (br.readLine().also { line = it } != null) {
                    val parts = line!!.split(",")
                    monsterList.add(Monster(parts[1], parts[0]))
                }

                dungeon = Dungeon(dungeonName, dungeonLevel, monsterList)
            }

        } else {
            throw IOException("Can't read dungeon file.")
        }
    }

    /**
     * Guarda el grupo de jugadores.
     */
    private fun setPlayerParty(playerParty: ArrayList<Character>) {
        this.playerParty = ArrayList(playerParty)
    }

    /**
     * Intenta equipar una recompensa a un jugador.
     * Llama al método correspondiente según el tipo.
     */
    private fun equipPrize(player: Character, prize: Equipment): Boolean {
        return when (prize.javaClass.simpleName) {
            "Weapon" -> player.equipWeapon(prize as Weapon)
            "Armor" -> player.equipArmor(prize as Armor)
            "Heirloom" -> player.equipHeirloom(prize as Heirloom)
            else -> false
        }
    }
}
