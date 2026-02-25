class Lampara {

    var encendida: Boolean = false

    fun encender() {
        encendida = true
    }

    fun apagar() {
        encendida = false
    }
    fun estado(): String {
        return if (encendida) {
            "Encendida"
        } else {
            "Apagada"
        }
    }
}
fun main() {

    val lampara = Lampara()

    println("Estado inicial: " + lampara.estado())

    lampara.encender()
    println("Después de encender: " + lampara.estado())

    lampara.apagar()
    println("Después de apagar: " + lampara.estado())
}