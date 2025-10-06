package EJ3

class Congelados (fechaCaducidad:String, numLote:String, var temperatura:Int):Producto(fechaCaducidad, numLote){
    override fun toString(): String {
        return super.toString()+"Congelados(temperatura=$temperatura)"
    }
}