fun main() {
    try {
        println("Введите число a")
        var a = readln()!!.toDouble()
        println("Введите число b")
        var b = readln()!!.toDouble()
        var SrKv = Math.sqrt((a*a+b*b))/2
        var SrMd = Math.abs(a) + Math.abs(b)/2
        if(SrKv >= 0 && SrMd >= 0)
        {
            println("Среднее арифметическое квадратов = %.2f".format (SrKv))
            println("Среднее арифметическое модулей = %.2f".format (SrMd))
        }
        else
        {
            println("Неверно введены данные")
        }
    }
    catch (e:NumberFormatException)
    {
        println("Неверный формат данных")
    }
}