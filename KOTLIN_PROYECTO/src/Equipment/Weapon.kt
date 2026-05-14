package Equipment

import Characters.Stats

/**
 * Clase Weapon.
 * Representa un arma que puede equipar el personaje.
 * Incluye su tipo y si usa una o dos manos.
 */
class Weapon : Equipment {

    /** Número de manos que necesita: 1 o 2. */
    private var hands: Int = -1

    /** Tipo de arma. */
    private var type: String = ""

    /** Constructor por defecto. */
    constructor() : super() {
        hands = -1
        type = ""
    }

    /**
     * Constructor con datos.
     *
     * @param name nombre del arma
     * @param equipmentStats estadísticas que aporta
     * @param rarity rareza
     * @param value valor
     * @param type tipo de arma
     */
    constructor(
        name: String,
        equipmentStats: Stats,
        rarity: String,
        value: Int,
        type: String
    ) : super(name, equipmentStats, rarity, value) {
        setType(type)
        setHands()
    }

    /** Constructor de copia. */
    constructor(other: Weapon) : super(other) {
        this.hands = other.hands
        this.type = other.type
    }

    /** Devuelve cuántas manos necesita el arma. */
    fun getHands(): Int = hands

    /**
     * Asigna si es de 1 o 2 manos según el tipo.
     */
    fun setHands() {
        when (type.lowercase()) {
            "sword", "mace", "axe", "scepter", "dagger" -> hands = 1
            "greatsword", "hammer", "bow", "staff" -> hands = 2
            else -> throw IllegalArgumentException("Can't set weapon hands with wrong weapon type.")
        }
    }

    /** Devuelve el tipo de arma. */
    fun getType(): String = type

    /**
     * Asigna el tipo de arma.
     * Solo permite tipos válidos.
     */
    fun setType(type: String) {
        when (type.lowercase()) {
            "sword", "mace", "axe", "scepter", "dagger",
            "greatsword", "hammer", "bow", "staff" -> this.type = type

            else -> throw IllegalArgumentException("Weapon type not admited.")
        }
    }

    /** Devuelve el tipo general de equipamiento. */
    override fun getEquipmentType(): String = "Weapon"

    /** Devuelve información específica del arma. */
    override fun getEquipmentSpecs(): String = "Type:$type"

    /**
     * Compara dos armas.
     * Devuelve true si tienen los mismos datos.
     */
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Weapon) return false
        if (!super.equals(other)) return false

        if (hands != other.hands) return false
        if (type != other.type) return false

        return true
    }

    /** Devuelve un número basado en los datos del arma. */
    override fun hashCode(): Int {
        var result = super.hashCode()
        result = 31 * result + hands
        result = 31 * result + type.hashCode()
        return result
    }
}
