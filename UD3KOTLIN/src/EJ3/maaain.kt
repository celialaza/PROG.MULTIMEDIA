package EJ3

fun main(){

    val leche=Frescos("22032026","222","03032025","España")
    val tomates=Refrigerados("13082026","245","111")
    val lubina=Congelados("04062026","000",-3)

//Usar el getter implícito
    println("Fecha de caducidad de la Leche: ${leche.fechaCaducidad}")

//Usar el setter impícito
    println("Código original de los tomates: ${tomates.codigo}")
    tomates.codigo="123"
    println("Nuevo código: ${tomates.codigo}")

    println("Datos de la  leche: ")
    println(leche)
    println("Datos de los tomates: ")
    println(tomates)
    println("Datos de la lubina: ")
    println(lubina)
}