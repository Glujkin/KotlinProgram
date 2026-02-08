fun checkRange() {
    print("Введите число: ")
    val number = readln().toInt()

    if (number in 1..100) {
        println("Число в диапазоне 1-100")

        if (number in 10..50) {
            println("Число также входит в диапазон 10-50")
        }
    } else {
        println("Число вне допустимого диапазона")
    }

    val numbers = 1..10
    val letters = 'a'..'z'
    val reverse = 10 downTo 1
    val stepRange = 1..10 step 2
}
