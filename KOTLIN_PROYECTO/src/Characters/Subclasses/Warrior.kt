package Characters.Subclasses

import Characters.Character
import Characters.Stats
import Combat.Attack
import Equipment.Armor
import Equipment.Weapon
import GameDataManagement.CombatLogManager
import java.io.File
import java.util.Random

/**
 * Subclase Warrior.
 * Personaje físico que puede entrar en estado de furia.
 */
class Warrior : Character {

    /** Indica si el guerrero está en furia. */
    private var fury: Boolean = false

    /** Arma secundaria opcional. */
    private var extraWeapon: Weapon? = null

    /** Constructor por defecto. */
    constructor() : super()

    /** Constructor básico. */
    constructor(name: String, race: String, lvl: Int, isCPU: Boolean)
            : super(name, race, lvl, isCPU)

    /** Constructor con estadísticas personalizadas. */
    constructor(name: String, race: String, lvl: Int, stats: Stats, isCPU: Boolean)
            : super(name, race, lvl, stats, isCPU)

    /** Constructor de copia. */
    constructor(other: Warrior) : super(other) {
        extraWeapon = if (other.extraWeapon != null) Weapon(other.extraWeapon!!) else null
        fury = other.fury
    }

    /** Constructor desde archivo (no implementado). */
    constructor(characterSheet: File) : super() {
    }

    /** Devuelve si el guerrero está en furia. */
    fun isFury(): Boolean = fury

    /** Activa o desactiva la furia. */
    fun toggleFury() {
        if (fury)
            println("${getName()} calms down and face their enemy.")
        else
            println("${getName()} feels the RAGE!")
        fury = !fury
    }

    /** Ataque del guerrero: si está en furia, duplica el daño físico. */
    override fun attack(): Attack {
        return if (fury) {
            CombatLogManager.out("${getName()} is furious and attacks recklessly!")
            Attack(getStats().getAtk() * 2, "PHY")
        } else {
            super.attack()
        }
    }

    /** Defensa del guerrero: reduce daño según armadura o resistencia. */
    override fun defend(attack: Attack) {
        val totalDmg = when (attack.getDmgType()) {
            "PHY" -> attack.getDmgValue() - (getStats().getArm() / 2)
            "MAG" -> attack.getDmgValue() - (getStats().getRes() / 2)
            else -> throw IllegalArgumentException("Damage type must be PHY for physical or MAG for magical.")
        }

        if (totalDmg <= 0 && attack.getDmgType() != "STA")
            CombatLogManager.out("It doesn't even make a dent.")
        else if (attack.getDmgType() != "STA") {
            CombatLogManager.out("${getName()} receives $totalDmg points of damage.")
            getStats().receiveDmg(totalDmg)
        }
    }

    /** Nombre de la clase. */
    override fun getClassName(): String = "Warrior"

    /** Permite equipar un arma secundaria si el arma principal es de una mano. */
    fun equipExtraWeapon(w: Weapon): Boolean {
        if (getWeapon()!!.getHands() != 1 || !isWeaponValid(w)) return false
        extraWeapon = Weapon(w)
        return true
    }

    /** Subida de nivel del guerrero con mejoras aleatorias. */
    override fun onLevelUp() {
        val r = Random()

        if (r.nextInt(0, 100) >= 20)
            getStats().setHp(getStats().getHp() + (getStats().getHp() * 0.1).toInt())

        if (r.nextInt(0, 100) >= 25)
            getStats().setAtk(getStats().getAtk() + 2)

        if (r.nextInt(0, 100) >= 25)
            getStats().setArm(getStats().getArm() + 1)

        if (r.nextInt(0, 100) >= 50)
            getStats().setSpd(getStats().getSpd() + 1)

        if (r.nextInt(0, 100) >= 80)
            getStats().setRes(getStats().getRes() + 1)
    }

    /** Estadísticas base del guerrero. */
    override fun initializeStats(): Stats = Stats(120, 15, 10, 10, 5)

    /** Texto de la acción especial. */
    override fun displaySpecialAction(): String = "2. Toggle fury."

    /** Acción especial: activa o desactiva la furia. */
    override fun performSpecialAction(): Attack {
        toggleFury()
        return Attack(0, "STA")
    }

    /** Armas permitidas para el guerrero. */
    override fun isWeaponValid(w: Weapon): Boolean {
        return w.getType() == "Scepter" ||
                w.getType() == "Bow" ||
                w.getType() == "Staff"
    }

    /** Armadura permitida para el guerrero. */
    override fun isArmorValid(a: Armor): Boolean {
        return a.getType() == "Metal"
    }
}
