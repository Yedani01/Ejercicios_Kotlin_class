
class Termometro() {

    var temperatura: Double = 0.0


    fun subir(grados: Double) {
        temperatura += grados
    }


    fun bajar(grados: Double) {
        temperatura -= grados
    }

   
    fun mostrarTemperatura(): Double {
        return temperatura
    }
}

fun main() {

    val t = Termometro()

    t.subir(5.0)
    t.bajar(2.0)


    println(t.mostrarTemperatura())
}