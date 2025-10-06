package EJ3

class Frescos (fechaCaducidad:String, numLote:String, var fechaEnvasado:String, var pais:String):Producto(fechaCaducidad, numLote){
    override fun toString(): String {
        return super.toString()+"Frescos(fechaEnvasado='$fechaEnvasado', pais='$pais')"
    }
}