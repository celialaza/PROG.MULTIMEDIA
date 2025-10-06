package EJ2

import EJ1.SerVivo

fun main(){
    val persona1: Persona= Persona("celia", "Laza","987653467")
    val persona2:Persona=Persona("Ignacio","Cafarena","367845639")
    val cuenta1:Cuenta=Cuenta("333",20.20,persona1)
    val cuenta2:Cuenta=Cuenta("456",106.00,persona2)

    println("Valores y transacción de la persona1: ")
    cuenta1.transaccion(300.00,"ingreso")
    println(cuenta1)
    println("Valores y transacción de la persona2: ")
    println(cuenta2)
    cuenta2.transaccion(5.00,"reintegro")

}