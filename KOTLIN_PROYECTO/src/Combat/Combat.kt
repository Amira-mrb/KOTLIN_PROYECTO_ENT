package Combat

import Characters.Character
import Characters.Stats
import Characters.Subclasses.Monster
import Equipment.Equipment
import Equipment.Armor
import Equipment.Heirloom
import Equipment.Weapon
import GameDataManagement.CombatLogManager
import java.io.BufferedReader
import java.io.FileReader
import java.io.IOException
import kotlin.random.Random

/**
 * Clase Combat.
 * Gestiona combates individuales, combates en grupo y carga de tesoros.
 */
class Combat {

    companion object {

        /** Lista de tesoros cargados desde los archivos CSV. */
        private val treasures: ArrayList<Equipment> = loadTreasures()

        /**
         * Combate 1vs1 entre dos personajes.
         * Devuelve un objeto de equipo como recompensa.
         */
        @Throws(IOException::class)
        fun combat(player: Character, CPU: Character): Equipment {

            if (!CombatLogManager.hasLogStarted())
                CombatLogManager.startLog("${player.getName()} vs ${CPU.getName()}")

            CombatLogManager.out("The showdown between ${player.getName()} and ${CPU.getName()}... BEGINS!")

            val c1: Character
            val c2: Character

            // Determina quién ataca primero según velocidad
            if (checkFasterCharacter(player, CPU)) {
                c1 = player
                c2 = CPU
            } else {
                c1 = CPU
                c2 = player
            }

            // Bucle de combate hasta que uno muera
            while (!anybodyDead(c1, c2)) {

                // Golpe doble si el atacante es el doble de rápido
                if (doubleHit(c1, c2) && !anybodyDead(c1, c2)) {
                    c2.defend(c1.takeTurn())
                    visualizeHP(c1, c2)
                }

                if (!anybodyDead(c1, c2)) {
                    c2.defend(c1.takeTurn())
                    visualizeHP(c1, c2)
                }

                if (!anybodyDead(c1, c2)) {
                    c1.defend(c2.takeTurn())
                    visualizeHP(c1, c2)
                }
            }

            // Anuncia ganador y cierra log
            announceWinner(c1, c2)
            CombatLogManager.closeLog()

            // Devuelve un tesoro aleatorio
            return treasures[Random.nextInt(treasures.size)]
        }

        /**
         * Combate en grupo: lista de jugadores vs lista de monstruos.
         * Devuelve una lista de recompensas.
         */
        @Throws(IOException::class)
        fun groupCombat(players: ArrayList<Character>, CPU: ArrayList<Monster>): ArrayList<Equipment> {

            // Ordena por nivel para decidir líderes
            players.sortWith(compareByDescending { it.getLvl() })
            CPU.sortWith(compareByDescending { it.getLvl() })

            val playerLeader = players.first()
            val CPULeader = CPU.first()

            val prize = ArrayList<Equipment>()

            CombatLogManager.startLog("${playerLeader.getName()}'s party vs ${CPULeader.getName()}'s group.")

            // Combates 1vs1 hasta que un grupo muera
            while (players.isNotEmpty() && CPU.isNotEmpty()) {

                val combatPrize = combat(players.first(), CPU.first())

                if (CPU.first().isDead()) {
                    prize.add(combatPrize)
                    CPU.removeAt(0)
                } else {
                    players.removeAt(0)
                }
            }

            // Resultado final
            if (players.isEmpty()) {
                CombatLogManager.out("${playerLeader.getClassName()}'s party was wiped out from existence.")
            } else {
                CombatLogManager.out("${playerLeader.getClassName()}'s party was victorious!")
            }

            return prize
        }

        /** Muestra la vida restante de ambos combatientes. */
        private fun visualizeHP(c1: Character, c2: Character) {
            if (c1.getStats().getHp() > 0)
                println("${c1.getName()}: ${c1.getStats().getHp()}HP")
            else
                println("${c1.getName()}: DEAD")

            if (c2.getStats().getHp() > 0)
                println("${c2.getName()}: ${c2.getStats().getHp()}HP")
            else
                println("${c2.getName()}: DEAD")
        }

        /** Comprueba quién es más rápido. */
        private fun checkFasterCharacter(c1: Character, c2: Character): Boolean {
            return c1.calculateTotalStat("SPD") >= c2.calculateTotalStat("SPD")
        }

        /** Comprueba si un personaje duplica la velocidad del otro. */
        private fun doubleHit(c1: Character, c2: Character): Boolean {
            return c1.calculateTotalStat("SPD") >= c2.calculateTotalStat("SPD") * 2
        }

        /** Comprueba si alguien ha muerto. */
        private fun anybodyDead(c1: Character, c2: Character): Boolean {
            return c1.isDead() || c2.isDead()
        }

        /** Anuncia el ganador del combate. */
        private fun announceWinner(c1: Character, c2: Character) {
            if (c1.isDead())
                CombatLogManager.out("${c2.getName()} stands victorious over ${c1.getName()}.")
            if (c2.isDead())
                CombatLogManager.out("${c1.getName()} stands victorious over ${c2.getName()}.")
        }

        /** Carga todos los tesoros desde archivos CSV. */
        private fun loadTreasures(): ArrayList<Equipment> {
            val treasures = ArrayList<Equipment>()
            treasures.addAll(loadWeapons())
            treasures.addAll(loadArmors())
            treasures.addAll(loadHeirlooms())
            return treasures
        }

        /** Carga armas desde weapons.csv. */
        private fun loadWeapons(): ArrayList<Weapon> {
            val result = ArrayList<Weapon>()
            try {
                BufferedReader(FileReader("./DataFiles/Treasures/weapons.csv")).use { reader ->
                    reader.readLine() // skip header
                    var s: String?

                    while (reader.readLine().also { s = it } != null) {
                        val split = s!!.split(",")
                        val stats = generateStatsFromString(split[3], 1)
                        val w = Weapon(
                            split[0],
                            stats,
                            split[1],
                            split[4].toInt(),
                            split[2]
                        )
                        result.add(w)
                    }
                }
            } catch (e: IOException) {
                throw RuntimeException(e)
            }
            return result
        }

        /** Carga armaduras desde armor.csv. */
        private fun loadArmors(): ArrayList<Armor> {
            val result = ArrayList<Armor>()
            try {
                BufferedReader(FileReader("./DataFiles/Treasures/armor.csv")).use { reader ->
                    reader.readLine()
                    var s: String?

                    while (reader.readLine().also { s = it } != null) {
                        val split = s!!.split(",")
                        val stats = generateStatsFromString(split[4], 2)
                        val a = Armor(
                            split[0],
                            stats,
                            split[1],
                            split[5].toInt(),
                            split[2],
                            split[3]
                        )
                        result.add(a)
                    }
                }
            } catch (e: IOException) {
                throw RuntimeException(e)
            }
            return result
        }

        /** Carga heirlooms desde heirlooms.csv. */
        private fun loadHeirlooms(): ArrayList<Heirloom> {
            val result = ArrayList<Heirloom>()
            try {
                BufferedReader(FileReader("./DataFiles/Treasures/heirlooms.csv")).use { reader ->
                    reader.readLine()
                    var s: String?

                    while (reader.readLine().also { s = it } != null) {
                        val split = s!!.split(",")
                        val stats = generateStatsFromString(split[3], 3)
                        val h = Heirloom(
                            split[0],
                            stats,
                            split[1],
                            split[4].toInt(),
                            split[2]
                        )
                        result.add(h)
                    }
                }
            } catch (e: IOException) {
                throw RuntimeException(e)
            }
            return result
        }

        /** Genera estadísticas desde una cadena del CSV. */
        private fun generateStatsFromString(s: String, equipmentType: Int): Stats {
            val stats = Stats()
            val split = s.split("-")

            when (equipmentType) {
                1 -> { // Weapon
                    stats.setAtk(split[0].toInt())
                    stats.setSpd(split[1].toInt())
                    stats.setMag(split[2].toInt())
                    stats.setFth(split[3].toInt())
                }

                2 -> { // Armor
                    stats.setArm(split[0].toInt())
                    stats.setRes(split[1].toInt())
                    stats.setHp(split[2].toInt())
                }

                3 -> { // Heirloom
                    stats.setAtk(split[0].toInt())
                    stats.setSpd(split[1].toInt())
                    stats.setMag(split[2].toInt())
                    stats.setFth(split[3].toInt())
                    stats.setArm(split[4].toInt())
                    stats.setRes(split[5].toInt())
                    stats.setHp(split[6].toInt())
                }

                else -> throw IllegalArgumentException("Invalid equipment type.")
            }

            return stats
        }
    }
}
