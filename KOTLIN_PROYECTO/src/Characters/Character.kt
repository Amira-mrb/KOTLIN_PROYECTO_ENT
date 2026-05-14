package Characters

import Combat.Attack
import Equipment.Armor
import Equipment.Heirloom
import Equipment.Weapon
import GameDataManagement.CombatLogManager
import java.io.*
import java.util.*

/**
 * Clase base Character.
 * Representa a cualquier personaje del juego: jugadores, monstruos o NPCs.
 * Gestiona nombre, raza, nivel, estadísticas, equipo y acciones básicas.
 */
abstract class Character : Comparable<Character> {

    /** Datos principales del personaje. */
    private var name: String = ""
    private var race: String = ""
    private var lvl: Int = 0
    private var stats: Stats = Stats()

    /** Estados del personaje. */
    private var isDefending: Boolean = false
    private var isCPU: Boolean = false

    /** Equipo del personaje. */
    private var weapon: Weapon? = null
    private var armor: HashMap<String, Armor> = HashMap()
    private var heirlooms: ArrayList<Heirloom> = ArrayList()

    /** Constructor por defecto. */
    constructor()

    /** Constructor básico: inicializa stats y sube niveles si hace falta. */
    constructor(name: String, race: String, lvl: Int, isCPU: Boolean) {
        setName(name)
        setRace(race)
        setLvl(1)
        stats = initializeStats()
        repeat(lvl - 1) { levelUp() }
        this.isCPU = isCPU
    }

    /** Constructor con estadísticas personalizadas. */
    constructor(name: String, race: String, lvl: Int, stats: Stats, isCPU: Boolean) {
        setName(name)
        setRace(race)
        setLvl(lvl)
        setStats(stats)
        this.isCPU = isCPU
    }

    /** Constructor de copia. */
    constructor(other: Character) {
        this.name = other.name
        this.race = other.race
        this.lvl = other.lvl
        this.stats = Stats(other.stats)
        this.isCPU = other.isCPU
        this.weapon = other.weapon?.let { Weapon(it) }
        this.armor = HashMap(other.armor)
        this.heirlooms = ArrayList(other.heirlooms)
    }

    /** Getters básicos. */
    fun getName() = name
    fun getRace() = race
    fun getLvl() = lvl
    fun getStats() = stats
    fun isCPU() = isCPU
    fun isDead() = stats.getHp() <= 0

    /** Setters básicos. */
    fun setName(n: String) {
        name = n
    }

    fun setRace(r: String) {
        race = r
    }

    fun setLvl(l: Int) {
        lvl = l
    }

    fun setStats(s: Stats) {
        stats = Stats(s)
    }

    fun setCPU(cpu: Boolean) {
        isCPU = cpu
    }

    /** Sube un nivel y aplica mejoras. */
    fun levelUp() {
        lvl++
        onLevelUp()
    }

    /** Ataque básico del personaje. */
    open fun attack(): Attack {
        CombatLogManager.out("$name attacks!")
        return Attack(calculateTotalStat("ATK"), "PHY")
    }

    /** Defensa básica: reduce daño según ARM o RES. */
    open fun defend(attack: Attack) {
        val dmg = when (attack.getDmgType()) {
            "PHY" -> attack.getDmgValue() - calculateTotalStat("ARM")
            "MAG" -> attack.getDmgValue() - calculateTotalStat("RES")
            else -> 0
        }

        if (dmg > 0) {
            CombatLogManager.out("$name receives $dmg points of damage.")
            stats.receiveDmg(dmg)
        } else {
            CombatLogManager.out("It doesn't even make a dent.")
        }
    }

    /** Acción por turno: por defecto, atacar. */
    open fun takeTurn(): Attack {
        return attack()
    }

    /** Equipar un heirloom (siempre permitido por defecto). */
    open fun equipHeirloom(h: Heirloom): Boolean {
        heirlooms.add(h)
        return true
    }

    /** Equipar arma si no tiene una y es válida. */
    fun equipWeapon(w: Weapon): Boolean {
        if (weapon != null) return false
        if (!isWeaponValid(w)) return false
        weapon = Weapon(w)
        return true
    }

    /** Equipar armadura si no hay otra en esa pieza. */
    fun equipArmor(a: Armor): Boolean {
        if (armor.containsKey(a.getPiece())) return false
        armor[a.getPiece()] = a
        return true
    }

    /** Calcula un stat total sumando equipo y heirlooms. */
    fun calculateTotalStat(stat: String): Int {
        var total = stats.getStat(stat)

        if (stat in listOf("ARM", "RES", "HP")) {
            for (a in armor.values) total += a.getStat(stat)
        } else if (weapon != null) {
            total += weapon!!.getStat(stat)
        }

        for (h in heirlooms) total += h.getStat(stat)

        return total
    }

    /** Ordena personajes por velocidad y luego por nivel. */
    override fun compareTo(other: Character): Int {
        val spdCompare = other.stats.getSpd().compareTo(this.stats.getSpd())
        return if (spdCompare != 0) spdCompare else other.lvl.compareTo(this.lvl)
    }

    /** Devuelve el arma equipada. */
    fun getWeapon(): Weapon? = weapon

    /** Métodos abstractos que cada subclase debe implementar. */
    abstract fun getClassName(): String
    protected abstract fun onLevelUp()
    protected abstract fun initializeStats(): Stats
    protected abstract fun displaySpecialAction(): String
    protected abstract fun performSpecialAction(): Attack
    protected abstract fun isWeaponValid(w: Weapon): Boolean
    protected abstract fun isArmorValid(a: Armor): Boolean
}
