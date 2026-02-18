fun main() {
    try {
        println("Введите значение y")
        var y = readln()!!.toDouble()
        var fy = 0.0
        when
        {
            y>2 -> fy = y+2
            y<1 -> fy = y*y + 2*y + 0.3
            y in 1.0..2.0 -> fy =y*y*y + 2*(y*y) + 0.3*y + 1
        }
        println("f(y) =  %.2f".format (fy))
    }
    catch (e:NumberFormatException)
    {
        println("Неверный формат данных")
    }
}