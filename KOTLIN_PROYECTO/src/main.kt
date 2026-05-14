fun main() {
    // --- Pruebas de Estadísticas ---
    val stats = Characters.Stats(10, 5, 3, 2, 1)
    with(stats) {
        setHp(200)
        setAtk(50)
        setArm(30)
        setSpd(40)
        setRes(25)
        setMag(10)
        setFth(8)
    }
    println("Estadísticas manuales: $stats")

    val vit = Characters.Stats(100, 10, 5, 5, 5)
    vit.receiveDmg(30)
    println("Vida tras 30 de daño: ${vit.getHp()}")
    vit.receiveDmg(1000)
    println("Vida tras daño letal: ${vit.getHp()}")

    // --- Configuración de Personaje y Equipo ---
    val sword = Equipment.Weapon("TestSword", Characters.Stats(10, 0, 0, 0, 0, 0, 0), "common", 10, "Sword")
    val plate = Equipment.Armor("TestArmor", Characters.Stats(0, 0, 20, 0, 0, 0, 0), "common", 10, "chestguard", "Leather")
    val amulet = Equipment.Heirloom("TestAmulet", Characters.Stats(5, 0, 0, 0, 0, 0, 0), "common", 10, "Amulet")

    val warrior = Characters.Subclasses.Warrior("Abd", "Human", 1, Characters.Stats(50, 10, 5, 5, 5), false)

    warrior.equipWeapon(sword)
    warrior.equipArmor(plate)
    warrior.equipHeirloom(amulet)

    println("Ataque total (con arma/reliquia): ${warrior.calculateTotalStat("ATK")}")
    println("Defensa total (con armadura): ${warrior.calculateTotalStat("ARM")}")

    // --- Comparación de Velocidad ---
    val fast = Characters.Subclasses.Warrior("Futy", "Human", 1, Characters.Stats(50, 10, 5, 20, 5), false)
    val slow = Characters.Subclasses.Warrior("Lento", "Human", 1, Characters.Stats(50, 10, 5, 10, 5), false)
    println("¿Es el primero más rápido? ${fast > slow}")

    // --- Hunter y Carga de Archivos ---
    val hunter = Characters.Subclasses.Hunter("Rex", "Elf", 1, Characters.Stats(100, 10, 10, 10, 10), false, "Toby", "Canid")
    println("Ataque del cazador: ${hunter.attack()}")

    val file = java.io.File("testHunter.txt")
    file.writeText("""
        Name:NOMBRE_HUNTER
        Class:Hunter
        Race:Elf
        Lvl:3
        HP:100
        ATK:10
        ARM:5
        SPD:12
        RES:8
        MAG:0
        Owner:Player
    """.trimIndent())

    val loadedChar = GameDataManagement.GameLogger.readCharacter(file)
    println("Personaje cargado del TXT: $loadedChar")

    // --- Logs y Simulación de Combate ---
    GameDataManagement.CombatLogManager.apply {
        startLog("TestCombat")
        out("Iniciando prueba de combate...")
        closeLog()
    }

    val player = Characters.Subclasses.Warrior("Musa", "Orc", 3, Characters.Stats(120, 20, 10, 8, 5), false)
    val enemy = Characters.Subclasses.Monster("Amira", "Fang", 2, Characters.Stats(80, 15, 5, 6, 3), true)

    println("\n--- INICIO DEL COMBATE ---")
    Combat.Combat.combat(player, enemy)
    println("--- FIN DEL COMBATE ---")
}