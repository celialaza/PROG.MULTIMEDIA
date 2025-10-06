/*Escribe un programa que imprima “¿Cómo es el clima de hoy?”, dependiendo del número que insertes te
imprima los siguientes valores
• 1 = “Soleado”
• 2 = “Nublado”
• 3 = “Lluvioso”
• 4 = “Tormentoso”
• 5 = “Nevado”
• Si insertas cualquier otro valor debe imprimir “Pregúntale a Google”
Recomendación: Usa When.*/


fun main (){
    println("Cómo es el clima de hoy: ")
    var clima: Int = readLine()!!.toInt()

    when(clima){
        1 -> {
            println("Soleado")}
        2 -> {
            println("Nublado")}
        3 -> {
            println("Lluvioso")
        }
        4 -> {
            println("Tormentoso")
        }
        5 -> {
            println("Nevado")
        }
        else -> {
            println("Pregúntale a google")}
    }
}