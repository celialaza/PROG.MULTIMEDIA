package EJ2

class Cuenta(val numCuenta:String, saldo: Double, val propietario: Persona? ) {
    constructor(): this("",0.0,null)

    var saldo: Double=saldo
        set (value){
            if (saldo< 0){
                throw IllegalArgumentException("El saldo no puede ser menor que 0")
            } else {
                field= value
            }
        }


    override fun toString(): String {
        return  "Cuenta(numCuenta='$numCuenta', saldo=$saldo, propietario=$propietario)"
    }

    fun transaccion (cantidad:Double, tipoTransaccion:String){
        var resultado= 0.0
        if (tipoTransaccion.equals("reintegro", ignoreCase = true)){
            resultado=this.saldo-cantidad


        }else if (tipoTransaccion.equals("ingreso", ignoreCase = true)){
            resultado=this.saldo+cantidad
        }
        println("Transacción implementada: $tipoTransaccion -Nuevo saldo: $resultado")

    }


}