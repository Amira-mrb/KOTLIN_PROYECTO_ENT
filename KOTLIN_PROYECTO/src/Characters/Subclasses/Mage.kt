package Characters.Subclasses

import Characters.Character
import Characters.Stats
import Combat.Attack
import Equipment.Armor
import Equipment.Weapon
import GameDataManagement.CombatLogManager
import java.io.File
import java.io.IOException
import java.util.Random
import java.util.Scanner

/**
 * Subclase Mage.
 * Personaje centrado en magia ofensiva y hechizos utilitarios.
 */
class Mage : Character {

    /** Constructor por defecto. */
    constructor() : super()

    /** Constructor básico. */
    constructor(name: String, race: String, lvl: Int, isCPU: Boolean)
            : super(name, race, lvl, isCPU)

    /** Constructor con estadísticas personalizadas. */
    constructor(name: String, race: String, lvl: Int, stats: Stats, isCPU: Boolean)
            : super(name, race, lvl, stats, isCPU)

    /** Constructor de copia. */
    constructor(other: Mage) : super(other)

    /** Constructor desde archivo (no implementado). */
    @Throws(IOException::class)
    constructor(characterSheet: File) : super() {
    }

    /** Nombre de la clase. */
    override fun getClassName(): String {
        return "Mage"
    }

    /** Lanza un hechizo según la opción elegida. */
    private fun castSpell(spell: String): Attack {
        return when (spell) {
            "1" -> {
                CombatLogManager.out("${getName()} incantates: Fireball!")
                Attack((getStats().getMag() * 0.7).toInt(), "MAG")
            }

            "2" -> {
                CombatLogManager.out("${getName()} incantates: Arcane shield!")
                Attack(0, "STA")
            }

            "3" -> {
                CombatLogManager.out("${getName()} incantates: Zephyr!")
                Attack((getStats().getMag() * 0.3).toInt(), "MAG")
            }

            "4" -> {
                CombatLogManager.out("${getName()} incantates: Mind surge!")
                Attack(0, "STA")
            }

            else -> throw IllegalArgumentException("Choose a valid spell.")
        }
    }

    /** Subida de nivel con mejoras aleatorias en estadísticas mágicas. */
    override fun onLevelUp() {
        val r = Random()

        if (r.nextInt(0, 100) >= 65)
            getStats().setHp(getStats().getHp() + (getStats().getHp() * 0.1).toInt())

        if (r.nextInt(0, 100) >= 85)
            getStats().setAtk(getStats().getAtk() + 1)

        if (r.nextInt(0, 100) >= 65)
            getStats().setArm(getStats().getArm() + 1)

        if (r.nextInt(0, 100) >= 35)
            getStats().setSpd(getStats().getSpd() + 1)

        if (r.nextInt(0, 100) >= 20)
            getStats().setRes(getStats().getRes() + 1)

        if (r.nextInt(0, 100) >= 15)
            getStats().setMag(getStats().getMag() + 3)
    }

    /** Estadísticas base del mago. */
    override fun initializeStats(): Stats {
        return Stats(90, 5, 8, 10, 15, 30, 0)
    }

    /** Texto mostrado en el menú de combate. */
    override fun displaySpecialAction(): String {
        return "2. Cast a spell"
    }

    /** Acción especial: permite elegir un hechizo para lanzar. */
    override fun performSpecialAction(): Attack {
        val scan = Scanner(System.`in`)

        println("1. Fireball - Blast your opponent with a fiery incandescent orb.")
        println("2. Arcane shield - Protect yourself, magely.")
        println("3. Zephyr - Strong wind blasts your opponent away.")
        println("4. Mind surge - Your magic improves your reaction speed.")
        println("What do you want to cast?")

        return castSpell(scan.nextLine())
    }

    /** Armas válidas para el mago. */
    override fun isWeaponValid(w: Weapon): Boolean {
        return w.getType() == "Staff" || w.getType() == "Scepter"
    }

    /** El mago solo puede usar armaduras de tela. */
    override fun isArmorValid(a: Armor): Boolean {
        return a.getType() == "Cloth"
    }
}
