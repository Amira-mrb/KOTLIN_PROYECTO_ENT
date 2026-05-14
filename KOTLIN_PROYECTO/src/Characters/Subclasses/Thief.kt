package Characters.Subclasses

import Characters.Character
import Characters.Stats
import Combat.Attack
import Equipment.Armor
import Equipment.Weapon
import GameDataManagement.CombatLogManager
import java.util.Random

/**
 * Subclase Thief.
 * Personaje rápido y centrado en daño basado en velocidad.
 */
class Thief : Character {

    /** Constructor por defecto. */
    constructor() : super()

    /** Constructor básico. */
    constructor(name: String, race: String, lvl: Int, isCPU: Boolean)
            : super(name, race, lvl, isCPU)

    /** Constructor con estadísticas personalizadas. */
    constructor(name: String, race: String, lvl: Int, stats: Stats, isCPU: Boolean)
            : super(name, race, lvl, stats, isCPU)

    /** Constructor de copia. */
    constructor(other: Thief) : super(other)

    /** Nombre de la clase. */
    override fun getClassName(): String = "Thief"

    /** Subida de nivel con mejoras centradas en velocidad y daño. */
    override fun onLevelUp() {
        val r = Random()

        if (r.nextInt(0, 100) >= 60)
            getStats().setHp(getStats().getHp() + (getStats().getHp() * 0.1).toInt())

        if (r.nextInt(0, 100) >= 40)
            getStats().setAtk(getStats().getAtk() + 1)

        if (r.nextInt(0, 100) >= 60)
            getStats().setArm(getStats().getArm() + 1)

        if (r.nextInt(0, 100) >= 15)
            getStats().setSpd(getStats().getSpd() + 2)

        if (r.nextInt(0, 100) >= 60)
            getStats().setRes(getStats().getRes() + 1)
    }

    /** Estadísticas base del ladrón. */
    override fun initializeStats(): Stats = Stats(90, 12, 8, 15, 8)

    /** Texto mostrado en el menú de combate. */
    override fun displaySpecialAction(): String = "2. Steal"

    /** Acción especial: daño basado en velocidad. */
    override fun performSpecialAction(): Attack {
        CombatLogManager.out("${getName()} violently mugs their opponent!")
        return Attack(getStats().getSpd(), "MAG")
    }

    /** Armas permitidas: dagas y espadas. */
    override fun isWeaponValid(w: Weapon): Boolean {
        return w.getType() == "Dagger" || w.getType() == "Sword"
    }

    /** Armadura permitida: solo cuero. */
    override fun isArmorValid(a: Armor): Boolean {
        return a.getType() == "Leather"
    }
}
