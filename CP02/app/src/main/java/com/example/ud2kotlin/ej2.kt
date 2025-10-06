/*Haz un bucle for y while que obtenga la sumatoria de los números hasta n (ejemplo: para 5 debes obtener
15 (1+2+3+4+5), para 3 debes obtener 6). Imprime el resultado así: “La suma es 15” usando formatos de
String.*/
fun main() {
    println("Introduce un número: ")
    var num: Int = readLine()!!.toInt()
    var inicial: Int=1
    var final: Int=0
   /* while (inicial<=num){

        final = inicial+final
        inicial++
    }*/

    for (inicial in 1..num ){
        final = inicial+final
    }


    println("la suma es: $final")
}

