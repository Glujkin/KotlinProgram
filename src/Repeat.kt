fun multiplicationTable() {
    print("Введите число: ")
    val number = readln().toInt()

    repeat(10) { i ->
        println("$number x ${i + 1} = ${number * (i + 1)}")
    }
}

fun magicRitual() {
    println("Начинается магический ритуал!")

    repeat(5) { index ->
        println("Заклинание активировано! (Шаг ${index + 1})")
    }

    println("Ритуал завершён!")
}
