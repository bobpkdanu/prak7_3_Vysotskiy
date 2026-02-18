fun main() {
    try {
        println("Введите длину первого отрезка")
        var otr1 = readln()!!.toDouble()
        println("Введите длину второго отрезка")
        var otr2 = readln()!!.toDouble()
        println("Введите длину третьего отрезка")
        var otr3 = readln()!!.toDouble()
        var summ = 0.0
        if(otr1 <=0 || otr2 <=0 || otr3 <= 0)
        {
            println("Отрезок не может быть равен нулю или меньше")
            return
        }
        when
        {
            otr1 > otr2 && otr1 > otr3 -> summ = otr2+otr3
            otr2 > otr1 && otr2 > otr3 -> summ = otr1+otr3
            otr3 > otr1 && otr3 > otr2 -> summ = otr1+otr2
        }
        if (summ < otr1 || summ < otr2 || summ < otr3)
        {
            println("Построить треугольник невозможно")
        }
        else
        {
            when
            {
                otr1*otr1 == otr2*otr2 + otr3*otr3 -> println("Прямоугольный треугольник")
                otr3*otr3 == otr2*otr2 + otr1*otr1 -> println("Прямоугольный треугольник")
                otr2*otr2 == otr1*otr1 + otr3*otr3 -> println("Прямоугольный треугольник")

                otr1*otr1 != otr2*otr2 + otr3*otr3 -> println("не прямоугольный треугольник")
                otr3*otr3 != otr2*otr2 + otr1*otr1 -> println("не прямоугольный треугольник")
                otr2*otr2 != otr1*otr1 + otr3*otr3 -> println("не прямоугольный треугольник")
            }
        }
    }
    catch (e:NumberFormatException)
    {
        println("Неверный формат данных")
    }
}