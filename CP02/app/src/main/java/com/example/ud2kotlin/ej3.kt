/*Tenemos un Array de String de títulos de películas, imprime el título de la película con el título más largo.
Por ejemplo, si tenemos un array con los valores:
{“Jumanji”, “Toy Story”, “Pulp Fiction”, “Batman: El caballero de la noche”, “Kill Bill”}
Debería imprimir “Batman: El caballero de la noche”.
RETO OPCIONAL: Imprime el índice del título más largo, para el ejemplo anterior, debería imprimir el
3, porque es el índice de “Batman: El caballero de la noche”*/
fun main(){
    var pelis=mutableListOf("Jumanji", "Toy Story", "Pulp Fiction", "Batman: El caballero de la noche")
    var max:Int=0
    var i: Int=0
var nombre:String=""

    while (i<=pelis.size){
        for (peli in pelis){
            if(peli.length> max)
max = peli.length
nombre=peli
i++ }

        }
    println("${nombre}")
}
