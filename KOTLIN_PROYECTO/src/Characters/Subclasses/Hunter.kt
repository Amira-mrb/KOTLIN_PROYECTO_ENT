package Characters.Subclasses

import Characters.Character
import Characters.Stats
import Combat.Attack
import Equipment.Armor
import Equipment.Heirloom
import Equipment.Weapon
import GameDataManagement.CombatLogManager
import java.io.File
import java.io.IOException
import java.util.Random

/**
 * Subclase Hunter.
 * Personaje que combate junto a una mascota. Ambos atacan y suben de nivel.
 */
class Hunter : Character {

    /** Compañero animal del Hunter. */
    private var pet: AnimalCompanion

    /** Constructor por defecto: Hunter + mascota básica. */
    constructor() : super() {
        this.pet = AnimalCompanion()
    }

    /** Constructor con mascota personalizada. */
    constructor(name: String, race: String, lvl: Int, isCPU: Boolean, petName: String, petRace: String)
            : super(name, race, lvl, isCPU) {
        this.pet = AnimalCompanion(petName, petRace, lvl, true)
    }

    /** Constructor con stats personalizados + mascota personalizada. */
    constructor(name: String, race: String, lvl: Int, stats: Stats, isCPU: Boolean, petName: String, petRace: String)
            : super(name, race, lvl, stats, isCPU) {
        this.pet = AnimalCompanion(petName, petRace, lvl, true)
    }

    /** Constructor con stats personalizados + mascota por defecto. */
    constructor(name: String, race: String, lvl: Int, stats: Stats, isCPU: Boolean)
            : super(name, race, lvl, stats, isCPU) {
        this.pet = AnimalCompanion()
    }

    /** Constructor de copia. */
    constructor(other: Hunter) : super(other) {
        this.pet = AnimalCompanion(other.pet)
    }

    /** Constructor desde archivo (no implementado). */
    @Throws(IOException::class)
    constructor(characterSheet: File) : super() {
        this.pet = AnimalCompanion()
    }

    /** Ataque combinado del Hunter y su mascota. */
    override fun attack(): Attack {
        CombatLogManager.out("${getName()} and ${pet.getName()} attack in perfect sync!")
        val hunterDmg = super.attack().getDmgValue()
        val petDmg = pet.attack().getDmgValue()
        return Attack(hunterDmg + petDmg, "PHY")
    }

    /** Nombre de la clase. */
    override fun getClassName(): String = "Hunter"

    /** Intenta equipar un Heirloom; si no puede, lo intenta la mascota. */
    override fun equipHeirloom(h: Heirloom): Boolean {
        if (super.equipHeirloom(h)) return true
        return pet.equipHeirloom(h)
    }

    /** Subida de nivel con mejoras aleatorias + level up de la mascota. */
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

        pet.levelUp()
    }

    /** Stats base del Hunter. */
    override fun initializeStats(): Stats {
        return Stats(100, 10, 10, 12, 10)
    }

    /** Texto de la acción especial. */
    override fun displaySpecialAction(): String {
        return "2. Cheer on your pet"
    }

    /** Acción especial: anima a la mascota (sin daño). */
    override fun performSpecialAction(): Attack {
        CombatLogManager.out("\"C'mon, ${pet.getName()} go get'em!\"")
        return Attack(0, "STA")
    }

    /** Armas permitidas para el Hunter. */
    override fun isWeaponValid(w: Weapon): Boolean {
        return w.getType() == "Sword" ||
                w.getType() == "Axe" ||
                w.getType() == "Dagger" ||
                w.getType() == "Bow"
    }

    /** El Hunter solo usa armaduras de cuero. */
    override fun isArmorValid(a: Armor): Boolean {
        return a.getType() == "Leather"
    }

    /**
     * Clase interna que representa a la mascota del Hunter.
     * Sus stats dependen del Hunter y solo puede equipar amuletos.
     */
    private inner class AnimalCompanion : Character {

        /** Constructor por defecto. */
        constructor() : super()

        /** Constructor básico. */
        constructor(name: String, race: String, lvl: Int, isCPU: Boolean)
                : super(name, race, lvl, isCPU)

        /** Constructor con stats personalizados. */
        constructor(name: String, race: String, lvl: Int, stats: Stats, isCPU: Boolean)
                : super(name, race, lvl, stats, isCPU)

        /** Constructor de copia. */
        constructor(other: AnimalCompanion) : super(other)

        /** La mascota solo puede equipar amuletos. */
        override fun equipHeirloom(heirloom: Heirloom): Boolean {
            if (heirloom.getType() != "Amulet") return false
            return super.equipHeirloom(heirloom)
        }

        /** Subida de nivel recalculando stats según el Hunter. */
        override fun onLevelUp() {
            super.setStats(updateStats())
        }

        /** Stats iniciales basados en el Hunter. */
        override fun initializeStats(): Stats {
            return updateStats()
        }

        override fun displaySpecialAction(): String = ""

        override fun performSpecialAction(): Attack = Attack(0, "STA")

        override fun isWeaponValid(w: Weapon): Boolean = false

        override fun isArmorValid(a: Armor): Boolean = false

        /** Calcula los stats de la mascota según su raza. */
        private fun updateStats(): Stats {
            val hunterStats = this@Hunter.getStats()

            return when (getRace()) {
                "Canid" -> Stats(
                    (hunterStats.getHp() * 0.2).toInt(),
                    (hunterStats.getAtk() * 0.2).toInt(),
                    (hunterStats.getArm() * 0.2).toInt(),
                    (hunterStats.getSpd() * 0.2).toInt(),
                    (hunterStats.getRes() * 0.2).toInt()
                )

                "Feline" -> Stats(
                    (hunterStats.getHp() * 0.15).toInt(),
                    (hunterStats.getAtk() * 0.3).toInt(),
                    (hunterStats.getArm() * 0.15).toInt(),
                    (hunterStats.getSpd() * 0.3).toInt(),
                    (hunterStats.getRes() * 0.15).toInt()
                )

                "Raptor" -> Stats(
                    (hunterStats.getHp() * 0.05).toInt(),
                    (hunterStats.getAtk() * 0.15).toInt(),
                    (hunterStats.getArm() * 0.05).toInt(),
                    (hunterStats.getSpd() * 0.35).toInt(),
                    (hunterStats.getRes() * 0.25).toInt()
                )

                else -> throw IllegalArgumentException("The animal companion species must be either Canid, Feline or Raptor.")
            }
        }

        override fun getClassName(): String = "Pet"
    }
}
