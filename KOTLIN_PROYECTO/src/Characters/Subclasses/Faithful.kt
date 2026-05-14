package Characters.Subclasses

import Characters.Character
import Characters.Stats
import Combat.Attack
import GameDataManagement.CombatLogManager

/**
 * Clase abstracta que representa a los personajes "devotos" del juego.
 *
 * Un Faithful es un tipo especial de personaje que puede realizar
 * una acción única: pedir un milagro. Esta clase define la estructura
 * básica y deja el milagro concreto a las subclases (como Priest o Paladin).
 */
abstract class Faithful : Character {

    /**
     * Constructor vacío. Crea un Faithful sin datos iniciales.
     */
    constructor() : super()

    /**
     * Constructor básico para crear un Faithful con nombre, raza, nivel
     * y si es controlado por la CPU.
     */
    constructor(name: String, race: String, lvl: Int, isCPU: Boolean)
            : super(name, race, lvl, isCPU)

    /**
     * Constructor completo que permite asignar estadísticas personalizadas.
     */
    constructor(name: String, race: String, lvl: Int, stats: Stats, isCPU: Boolean)
            : super(name, race, lvl, stats, isCPU)

    /**
     * Constructor de copia. Permite duplicar otro Faithful.
     */
    constructor(other: Faithful) : super(other)

    /**
     * Devuelve el texto que se mostrará en el menú de combate
     * para indicar la acción especial del Faithful.
     */
    override fun displaySpecialAction(): String {
        return "2. Pray for a miracle."
    }

    /**
     * Ejecuta la acción especial del Faithful.
     * Muestra un mensaje en el registro de combate y llama al milagro
     * que definirá cada subclase.
     */
    override fun performSpecialAction(): Attack {
        CombatLogManager.out("${getName()} gets ready to call on their god!")
        return castMiracle()
    }

    /**
     * Método abstracto que cada subclase debe implementar.
     * Representa el milagro concreto que realiza el personaje.
     */
    protected abstract fun castMiracle(): Attack
}
