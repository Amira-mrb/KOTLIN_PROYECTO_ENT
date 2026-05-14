package Combat

/**
 * Clase Attack.
 * Representa un ataque con un valor de daño y un tipo de daño.
 */
class Attack {

    /** Cantidad de daño. */
    private var dmgValue: Int = 0

    /** Tipo de daño (PHY, MAG o STA). */
    private var dmgType: String = ""

    /** Constructor por defecto: daño 0 y tipo vacío. */
    constructor()

    /**
     * Constructor con parámetros.
     *
     * @param dmgValue valor del daño
     * @param dmgType tipo de daño
     */
    constructor(dmgValue: Int, dmgType: String) {
        this.dmgValue = dmgValue
        this.dmgType = dmgType
    }

    /** Devuelve el valor del daño. */
    fun getDmgValue(): Int = dmgValue

    /** Asigna el valor del daño. */
    fun setDmgValue(value: Int) {
        dmgValue = value
    }

    /** Devuelve el tipo de daño. */
    fun getDmgType(): String = dmgType

    /**
     * Asigna el tipo de daño.
     * Solo acepta PHY, MAG o STA.
     */
    fun setDmgType(type: String) {
        when (type.uppercase()) {
            "PHY", "MAG", "STA" -> dmgType = type
            else -> throw IllegalArgumentException(
                "Damage type must be either PHY for physical, MAG for magical or STA for status change."
            )
        }
    }

    /** Representación en texto del ataque. */
    override fun toString(): String {
        return "Attack(dmg=$dmgValue, type=$dmgType)"
    }
}
