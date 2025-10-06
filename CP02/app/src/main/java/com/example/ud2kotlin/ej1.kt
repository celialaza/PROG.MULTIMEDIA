

/*Crea un programa que te pida una cantidad en miligramos para una poción mágica, el valor debe ser de
tipo entero, si el valor es mayor a 100 imprime “¡Felicidades, es una buena poción!”, de lo contrario
imprime “La poción es mediocre, sangre sucia inmunda”*/

fun main() {
    println("Introduce los miligramos para la poción: ")

    var miligramos: Int = readLine()!!.toInt()
    if (miligramos>100){
        println("¡Felicidades, es una buena poción!")
    }else{
        println("La poción es mediocre, sangre sucia inmunda")
    }


}