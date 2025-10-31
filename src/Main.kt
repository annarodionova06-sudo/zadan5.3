import kotlin.math.sqrt

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main()
{
    var count = 0
    while (true)
    {
        println("Введите количество точек(больше 2): ")
        try {
            count = readln().toInt()
        if (count > 2)break
            println("Ошибка! Введите число больше 2!")
        } catch (e: Exception)
        {
            println("Ошибка! Введите целое число")
        }
    }
    val points = Array(count) {Point()
    }
    //ставим диапозон и вводим координаты для каждой точки
    for (i in 0 until count){
        points[i].inputPoint("p${i+ 1}")
   }
    var minDist = 1000000.0
    var maxDist = 0.0
    var minPoint1 = 0
    var minPoint2 = 0

    var maxPoint1 = 0
    var maxPoint2 = 0
    for(i in 0 until count){
        for(j in i+1 until count){
            val dx = points[i].x - points[j].x
            val dy = points[i].y - points[j].y
            val dist = sqrt(dx * dx + dy * dy)
            if (dist < minDist) {
            minDist = dist
                minPoint1 = i
                minPoint2 = j
            }
            if (dist > maxDist)
            {
                maxDist = dist
                maxPoint1 = i
                maxPoint2 = j
            }
        }

    }
    println("Минимальное значение ${minDist}")
    println("Между точками ${minPoint1+1} и ${minPoint2+1}")
    println("Максимальное значение ${maxDist}")
    println("Между точками ${maxPoint1 +1} и ${maxPoint2 +1}")
}