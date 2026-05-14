package GameMap

import Characters.Subclasses.Monster
import kotlin.random.Random

/**
 * Clase Dungeon.
 * Representa una mazmorra con nombre, nivel recomendado y un conjunto de monstruos.
 */
class Dungeon {

    /** Nombre de la mazmorra. */
    private var name: String = ""

    /** Nivel recomendado. */
    private var level: Int = 0

    /** Conjunto de monstruos que pueden aparecer. */
    private var monsters: HashSet<Monster> = HashSet()

    /** Constructor por defecto. */
    constructor() {
        name = ""
        level = 0
        monsters = HashSet()
    }

    /**
     * Constructor con datos.
     *
     * @param name nombre de la mazmorra
     * @param level nivel recomendado
     * @param monsters conjunto de monstruos
     */
    constructor(name: String, level: Int, monsters: HashSet<Monster>) {
        this.name = name
        this.level = level
        this.monsters = HashSet(monsters)
    }

    /** Devuelve el nombre. */
    fun getName(): String {
        return name
    }

    /** Asigna el nombre. */
    fun setName(name: String) {
        this.name = name
    }

    /** Devuelve el nivel recomendado. */
    fun getLevel(): Int {
        return level
    }

    /** Asigna el nivel recomendado. */
    fun setLevel(level: Int) {
        this.level = level
    }

    /** Devuelve el conjunto de monstruos. */
    fun getMonsters(): HashSet<Monster> {
        return monsters
    }

    /** Asigna el conjunto de monstruos. */
    fun setMonsters(monsters: HashSet<Monster>) {
        this.monsters = HashSet(monsters)
    }

    /**
     * Devuelve un monstruo aleatorio.
     * IMPORTANTE: se clona para no mutar el original.
     */
    fun randomEncounter(): Monster {

        // SELECCIONA UN MONSTRUO BASE
        val base = monsters.elementAt(Random.nextInt(monsters.size))

        // *** FIX DEL BUCLE ***
        // CLONAMOS EL MONSTRUO PARA NO MODIFICAR EL ORIGINAL
        val encounter = Monster(base.getName(), base.getRace())

        // SUBIMOS DE NIVEL SOLO A LA COPIA
        val times = Random.nextInt(level - 3, level + 3)
        for (i in 0 until times) {
            encounter.levelUp()
        }

        return encounter
    }

    /**
     * Devuelve entre 1 y 3 monstruos aleatorios para un combate.
     */
    fun randomFight(): ArrayList<Monster> {
        val encounters = ArrayList<Monster>()
        val count = Random.nextInt(1, 4)

        for (i in 0 until count) {
            encounters.add(randomEncounter())
        }

        return encounters
    }
}
