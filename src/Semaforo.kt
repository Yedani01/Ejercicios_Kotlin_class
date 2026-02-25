class Semaforo {

    var color: String = "Rojo"

    fun Rojo() {
        color = "Rojo"
    }

    fun Amarillo() {
        color = "Amarillo"
    }

    fun Verde() {
        color = "Verde"
    }

    fun Color(): String {
        return color
    }
}
fun main() {

    val semaforo = Semaforo()

    semaforo.Verde()
    println(semaforo.Color())

    semaforo.Amarillo()
    println(semaforo.Color())

    semaforo.Rojo()
    println(semaforo.Color())
}