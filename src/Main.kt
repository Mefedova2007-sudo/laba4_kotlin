fun main() {
    //Task 1
    showGameLogo()

    //Task 2
    showEnemy(n = "Гоблин", l = 23)
    showEnemy(n = "Орк", l = 7)

    //Task 3
    spawnEnemy("Волк")
    spawnEnemy("Дракон", 2, true)

    //Task 4
    spawnEnemy("Тролль", 300)
    spawnEnemy("Мопсярочник", 500, true)

    //Task 5
    createQuest("Найти кота")
    createQuest("Спасти принцессу", 100, true)

    //Task 6
    println("Опыт для 5 уровня: ${calculateXP(5)}")

    //Task 7
    println("Меч в инвентаре: ${checkInventory("Меч")}")
    println("Зелье в инвентаре: ${checkInventory("Зелье")}")

    //Task 8
    castSpell()
    castSpell("Огненный шар")
    castSpell("Ледяная стрела", 50)

    //Task 9
    println(createWeapon("Меч"))
    println(createWeapon("Лук", 25))
    println(createWeapon(30, true))

    //Task 10
    heal()
    heal(25)
    heal(50, true)
}
fun showGameLogo() = println("=== EPIC QUEST ===")

fun showEnemy(n: String, l: Int) = println("Враг: $n (Уровень: $l)")

fun spawnEnemy(n: String, h: Int = 100, b: Boolean = false) =
    println("Враг: $n (Здоровье: $h HP${if (b) " | БОСС!" else ""}")

fun createQuest(t: String, r: Int = 50, m: Boolean = false) =
    println("Квест: $t (Награда: $r золота${if (m) " | ОСНОВНОЙ" else ""})")

fun calculateXP(l: Int) = l * 1000

fun checkInventory(i: String) = i == "Меч"

fun castSpell() = println("Каст случайного заклинания!")
fun castSpell(s: String) = println("Каст заклинания $s!")
fun castSpell(s: String, p: Int) = println("Каст $s с силой $p!")

fun createWeapon(n: String) = "Оружие: $n"
fun createWeapon(n: String, d: Int) = "Оружие: $n (Урон: $d)"
fun createWeapon(d: Int, m: Boolean) = "${if (m) "Магическое" else "Обычное"} оружие (Урон: $d)"

fun heal() = println("Лечение: +10 HP")
fun heal(a: Int) = println("Лечение: +$a HP")
fun heal(a: Int, p: Boolean) = println(if (p) "Выпито зелье (+$a HP)" else "Заклинание лечения (+$a HP)")

