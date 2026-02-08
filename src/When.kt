fun getMonthName() {
    print("Введите номер месяца (1-12): ")
    val monthNumber = readln().toInt()

    val month = when (monthNumber) {
        1 -> "Январь"
        2 -> "Февраль"
        3 -> "Март"
        4 -> "Апрель"
        5 -> "Май"
        6 -> "Июнь"
        7 -> "Июль"
        8 -> "Август"
        9 -> "Сентябрь"
        10 -> "Октябрь"
        11 -> "Ноябрь"
        12 -> "Декабрь"
        else -> "Неверный номер месяца"
    }

    println("Месяц: $month")
}

fun checkDayOfWeek() {
    print("Введите день недели (1-7): ")
    val day = readln().toInt()

    when (day) {
        in 1..5 -> println("Рабочий день")
        6, 7 -> println("Выходной")
        else -> println("Неверный день")
    }
}
