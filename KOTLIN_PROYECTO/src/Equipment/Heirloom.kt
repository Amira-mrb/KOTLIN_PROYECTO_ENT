package Equipment

import Characters.Stats

/**
 * Clase Heirloom.
 * Representa un objeto especial que puede equipar el personaje.
 * Puede ser un anillo o un amuleto.
 */
class Heirloom : Equipment {

    /** Tipo de objeto: ring o amulet. */
    private var type: String = ""

    /** Constructor por defecto. */
    constructor() : super() {
        type = ""
    }

    /**
     * Constructor con datos.
     *
     * @param name nombre del objeto
     * @param equipmentStats estadísticas que aporta
     * @param rarity rareza
     * @param value valor
     * @param type tipo de heirloom
     */
    constructor(
        name: String,
        equipmentStats: Stats,
        rarity: String,
        value: Int,
        type: String
    ) : super(name, equipmentStats, rarity, value) {
        setType(type)
    }

    /** Constructor de copia. */
    constructor(other: Heirloom) : super(other) {
        this.type = other.type
    }

    /** Devuelve el tipo del heirloom. */
    fun getType(): String = type

    /**
     * Asigna el tipo.
     * Solo permite ring o amulet.
     */
    fun setType(type: String) {
        when (type.lowercase()) {
            "ring", "amulet" -> this.type = type
            else -> throw IllegalArgumentException("Heirlooms can only be rings or amulets.")
        }
    }

    /** Devuelve el tipo general de equipamiento. */
    override fun getEquipmentType(): String = "Heirloom"

    /** Devuelve información específica del objeto. */
    override fun getEquipmentSpecs(): String = "Type:$type"

    /**
     * Compara dos heirlooms.
     * Devuelve true si tienen los mismos datos.
     */
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Heirloom) return false
        if (!super.equals(other)) return false

        if (type != other.type) return false

        return true
    }

    /** Devuelve un número basado en los datos del objeto. */
    override fun hashCode(): Int {
        var result = super.hashCode()
        result = 31 * result + type.hashCode()
        return result
    }
}
