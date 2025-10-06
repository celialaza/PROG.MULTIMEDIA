package EJ3

class Refrigerados (fechaCaducidad:String, numLote:String, var codigo:String):Producto(fechaCaducidad, numLote){
    override fun toString(): String {
        return super.toString()+"Refrigerados(codigo='$codigo')"
    }
}