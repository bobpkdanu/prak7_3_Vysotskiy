fun main() {
    try {

        println("Введите сопротивление R1")
        var R1 = readln()!!.toDouble()
        println("Введите сопротивление R2")
        var R2 = readln()!!.toDouble()
        println("Введите сопротивление R3")
        var R3 = readln()!!.toDouble()
        if (R1 <= 0 || R2 <= 0 || R3 <= 0)
        {
            println("Сопротивление не может быть отрицательным и равняться нулю")
        }
        else
        {
            var R = 0.0
            R = 1/R1 + 1/R2 + 1/R3
            var Rsum = 1/R
            println("Сопротивление соединения = %.2f".format(Rsum))
        }

    }
    catch (e:NumberFormatException)
    {
        println("Неверный формат данных")
    }
}