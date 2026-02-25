class Reproductor {

    var cancion: String = ""
    var reproduciendo: Boolean = false

    fun reproducir(cancion1: String) {
        cancion = cancion1
        reproduciendo = true
    }

    fun pausar() {
        reproduciendo = false
    }

    fun estado(): String {
        return if (reproduciendo) {
            "Reproduciendo $cancion"
        } else {
            "Pausado"
        }
    }
}

fun main() {

    val rep= Reproductor()

    rep.reproducir("Demencia junior h")
    println(rep.estado())
    rep.pausar()
    println(rep.estado())
}