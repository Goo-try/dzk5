fun main() {
    val stringBox = Box<String, String, String>("10.0", "15", "5.5")
    val intBox = Box<Int, Int, Int>(10, 20, 30)
    val floatBox = Box<Float, Float, Float>(1.5f, 2.5f, 6.0f)


    println()
    println("Box String: ${stringBox.item1}, ${stringBox.item2}, ${stringBox.item3}")
    println("Box Int: ${intBox.item1}, ${intBox.item2}, ${intBox.item3}")
    println("Box Float: ${floatBox.item1}, ${floatBox.item2}, ${floatBox.item3}")


    val sumString = stringBox.item1.toFloat() + stringBox.item2.toFloat() + stringBox.item3.toFloat()
    val sumInt = intBox.item1 + intBox.item2 + intBox.item3
    val sumFloat = floatBox.item1 + floatBox.item2 + floatBox.item3

    val totalSum = sumString + sumInt + sumFloat

    println("\nСумма всех чисел: ${String.format("%.3f", totalSum)}")
}
