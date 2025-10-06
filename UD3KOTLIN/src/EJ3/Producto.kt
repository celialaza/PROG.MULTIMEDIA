package EJ3
//En kotlin, al declarar una clase con propiedades,los constructores, getters
// y setters básicos ya están incluidos automáticamente.
open class Producto (var fechaCaducidad:String, var numLote:String){
    override fun toString(): String {
        return "Producto(fechaCaducidad='$fechaCaducidad', numLote='$numLote')"
    }
}