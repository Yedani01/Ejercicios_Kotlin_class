class Puerta() {

    var abierta: Boolean = false


    fun abrir() {
        abierta = true
    }
    fun cerrar() {
        abierta = false
    }
    fun estado(): String {
        return if (abierta) "Abierta" else "Cerrada"
    }
}
fun main() {
    val puerta = Puerta()
    puerta.cerrar()
    puerta.abrir()
    println(puerta.estado())
}