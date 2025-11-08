package model

import java.time.LocalDate
import utils.calcularProximaVacunacion

data class Mascota(
    val nombre: String,
    val especie: String,
    val edad: Int,
    val dueño: Dueño,
    val fechaUltimaVacuna: LocalDate
) {
    fun mostrarInformacion(): String {
        val proximaVacuna = calcularProximaVacunacion(fechaUltimaVacuna, especie)
        return """
            Mascota: $nombre
            Especie: $especie
            Edad: $edad años
            Próxima vacunación: $proximaVacuna
        """.trimIndent()
    }
}