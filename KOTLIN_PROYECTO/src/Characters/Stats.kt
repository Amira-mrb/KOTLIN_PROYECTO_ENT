package Characters

/**
 * Clase Stats.
 * Contiene todas las estadísticas base de un personaje.
 */
class Stats {

    /** Valores de las estadísticas. */
    private var hp: Int = 0
    private var atk: Int = 0
    private var arm: Int = 0
    private var spd: Int = 0
    private var res: Int = 0
    private var mag: Int = 0
    private var fth: Int = 0

    /** Constructor por defecto: todo a 0. */
    constructor()

    /** Constructor con estadísticas físicas básicas. */
    constructor(hp: Int, atk: Int, arm: Int, spd: Int, res: Int) {
        this.hp = hp
        this.atk = atk
        this.arm = arm
        this.spd = spd
        this.res = res
    }

    /** Constructor completo con estadísticas físicas y mágicas. */
    constructor(hp: Int, atk: Int, arm: Int, spd: Int, res: Int, mag: Int, fth: Int) {
        this.hp = hp
        this.atk = atk
        this.arm = arm
        this.spd = spd
        this.res = res
        this.mag = mag
        this.fth = fth
    }

    /** Constructor de copia. */
    constructor(other: Stats) {
        this.hp = other.hp
        this.atk = other.atk
        this.arm = other.arm
        this.spd = other.spd
        this.res = other.res
        this.mag = other.mag
        this.fth = other.fth
    }

    /** Getters y setters de cada stat. */
    fun getHp(): Int = hp
    fun setHp(value: Int) {
        hp = value
    }

    fun getAtk(): Int = atk
    fun setAtk(value: Int) {
        atk = value
    }

    fun getArm(): Int = arm
    fun setArm(value: Int) {
        arm = value
    }

    fun getSpd(): Int = spd
    fun setSpd(value: Int) {
        spd = value
    }

    fun getRes(): Int = res
    fun setRes(value: Int) {
        res = value
    }

    fun getMag(): Int = mag
    fun setMag(value: Int) {
        mag = value
    }

    fun getFth(): Int = fth
    fun setFth(value: Int) {
        fth = value
    }

    /** Resta vida al personaje sin permitir valores negativos. */
    fun receiveDmg(dmg: Int) {
        hp -= dmg
        if (hp < 0) hp = 0
    }

    /** Devuelve el valor de una stat según su nombre. */
    fun getStat(stat: String): Int {
        return when (stat.uppercase()) {
            "HP" -> getHp()
            "ATK" -> getAtk()
            "ARM" -> getArm()
            "SPD" -> getSpd()
            "RES" -> getRes()
            "MAG" -> getMag()
            "FTH" -> getFth()
            else -> throw IllegalArgumentException("Invalid stat: $stat")
        }
    }

    /** Representación en texto de todas las estadísticas. */
    override fun toString(): String {
        return "HP:$hp ATK:$atk ARM:$arm SPD:$spd RES:$res MAG:$mag FTH:$fth"
    }
}
