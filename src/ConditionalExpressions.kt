fun main() {
    performLevelEvaluation()
    executeAgeVerification()
    conductRangeCheck()
    analyzeCharacterInput()
    displayMultiplicationResults()
    presentMovieList()
    executeUserQuestionnaire()
}

fun performLevelEvaluation() {
    print("Введите ваш уровень: ")
    val level = readln().toInt()

    var status = ""
    var bonusHP = 0

    if (level < 10) {
        status = "Новичок"
        bonusHP = 10
    } else if (level < 50) {
        status = "Опытный"
        bonusHP = 30
    } else {
        status = "Легенда"
        bonusHP = 100
    }

    println("$status! Вы получаете +$bonusHP HP.")
}

fun executeAgeVerification() {
    print("Введите возраст: ")
    val age = readln().toInt()

    if (age < 12) {
        println("Вы ребёнок")
    } else if (age <= 17) {
        println("Вы подросток")
    } else {
        println("Вы взрослый")
    }
}

fun conductRangeCheck() {
    print("Введите число от 1 до 100: ")
    val number = readln().toInt()

    if (number in 1..100) {
        if (number in 10..50) {
            println("Число входит в диапазон 10-50")
        } else {
            println("Число не входит в диапазон 10-50")
        }
    } else {
        println("Число не соответствует условию")
    }
}

fun analyzeCharacterInput() {
    print("Введите символ: ")
    val symbol = readln().first()

    when (symbol) {
        in '0'..'9' -> println("Это цифра")
        in 'a'..'z', in 'A'..'Z' -> println("Это буква латинского алфавита")
        ' ' -> println("Это пробел")
        else -> println("Это спецсимвол")
    }
}

fun displayMultiplicationResults() {
    print("Введите число: ")
    val number = readln().toInt()

    repeat(10) { i ->
        println("$number x ${i + 1} = ${number * (i + 1)}")
    }
}

fun presentMovieList() {
    val movies = listOf(
        "Форрест Гамп",
        "Матрица",
        "Интерстеллар",
        "Король говорит",
        "Начало"
    )

    for (movie in movies) {
        println("Фильм: $movie (длина: ${movie.length} символов)")
    }
}

fun executeUserQuestionnaire() {
    print("Введите имя: ")
    val name = readln()

    print("Введите возраст: ")
    val age = readln().toInt()

    print("Введите любимый цвет: ")
    val color = readln()

    println("Привет, $name! Тебе $age лет, и ты любишь $color.")
}
