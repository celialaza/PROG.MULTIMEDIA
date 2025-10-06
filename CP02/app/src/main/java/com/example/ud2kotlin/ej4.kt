/*Escribe un programa que te diga si un Uber puede iniciar su recorrido. Para esto se necesitan dos cosas, que el conductor
esté cerca y que esté disponible, el programa te pedirá dos valores, la distancia del conductor en kilómetros y su
disponibilidad, donde false = no disponible y true = disponible, según los datos que insertes imprime lo siguiente
• Si la distancia es menor o igual a 0.5 km y el conductor está disponible, imprime “Listo para iniciar recorrido”
• Si la distancia es menor o igual a 0.5 km y el conductor NO está disponible, imprime, “Conductor cercano, pero no
disponible”
• Si la distancia es mayor a 0.5 km y el conductor está disponible, imprime, “Conductor disponible pero muy lejos,
aplicarán tarifas más altas”
• Si la distancia es mayor a 0.5 km y el conductor NO está disponible, imprime, “No hay conductores disponibles”
RETO OPCIONAL: Si no se cumplen las condiciones de “Listo para iniciar recorrido”, después de imprimir el mensaje, vuelve a pedir los datos
de distancia y disponibilidad*/
fun main() {
    var op:Int = 0
    do{
    println("Distancia del conductor: ")
    var distancia: Double = readLine()!!.toDouble()
    println("Disponibilidad del conductor: ")
    var disponibilidad: Boolean = readLine()!!.toBoolean()


    if (distancia<=0.5 && disponibilidad){
        op=1
        println("Listo para iniciar el recorrido")
    }else if (distancia<=0.5 && !disponibilidad){
        op=2
        println("Conductor cercano, pero no disponible")
    }else if(distancia>0.5 && disponibilidad){
        op=3
        println("Conductor disponible pero muy lejos. Tarifas más altas")
    }else if(distancia>0.5 && !disponibilidad){
        op=4
        println("Conductor no disponible")

    }
    }while(op != 1)
}
