package Characters.Subclasses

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
 * Subclase Paladin.
 * Guerrero sagrado que mezcla fuerza física y fe.
 */
class Paladin : Faithful {

    /** Constructor por defecto. */
    constructor() : super()

    /** Constructor básico. */
    constructor(name: String, race: String, lvl: Int, isCPU: Boolean)
            : super(name, race, lvl, isCPU)

    /** Constructor con estadísticas personalizadas. */
    constructor(name: String, race: String, lvl: Int, stats: Stats, isCPU: Boolean)
            : super(name, race, lvl, stats, isCPU)

    /** Constructor de copia. */
    constructor(other: Paladin) : super(other)

    /** Constructor desde archivo (no implementado). */
    @Throws(IOException::class)
    constructor(characterSheet: File) : super() {
    }

    /** Nombre de la clase. */
    override fun getClassName(): String = "Paladin"

    /** Subida de nivel con mejoras basadas en probabilidades. */
    override fun onLevelUp() {
        val r = Random()

        if (r.nextInt(0, 100) >= 50)
            getStats().setHp(getStats().getHp() + (getStats().getHp() * 0.15).toInt())

        if (r.nextInt(0, 100) >= 40)
            getStats().setAtk(getStats().getAtk() + 1)

        if (r.nextInt(0, 100) >= 30)
            getStats().setArm(getStats().getArm() + 2)

        if (r.nextInt(0, 100) >= 85)
            getStats().setSpd(getStats().getSpd() + 1)

        if (r.nextInt(0, 100) >= 50)
            getStats().setRes(getStats().getRes() + 1)

        if (r.nextInt(0, 100) >= 70)
            getStats().setFth(getStats().getFth() + 3)
    }

    /** Estadísticas base del paladín. */
    override fun initializeStats(): Stats = Stats(120, 10, 15, 5, 8, 0, 10)

    /** Armas permitidas: no puede usar arcos ni báculos. */
    override fun isWeaponValid(w: Weapon): Boolean {
        return w.getType() != "Bow" && w.getType() != "Staff"
    }

    /** Armadura permitida: solo metálica. */
    override fun isArmorValid(a: Armor): Boolean {
        return a.getType() == "Metal"
    }

    /** Milagros del paladín: elige uno y devuelve su efecto. */
    override fun castMiracle(): Attack {
        val scan = Scanner(System.`in`)

        println("1. Imbue weapon - Coat your weapon with the holiness of your faith.")
        println("2. Bastion of faith - Protect yourself, faithfully.")
        println("3. Sacred blast - Blind your opponent with your god's splendor.")
        println("What do you want to cast?")

        return when (scan.nextLine()) {
            "1" -> {
                CombatLogManager.out("${getName()} prays: Imbue weapon!")
                Attack(0, "STA")
            }

            "2" -> {
                CombatLogManager.out("${getName()} prays: Bastion of faith!")
                Attack(0, "STA")
            }

            "3" -> {
                CombatLogManager.out("${getName()} prays: Sacred blast!")
                Attack(0, "STA")
            }

            else -> throw IllegalArgumentException("Choose a valid miracle.")
        }
    }
}
