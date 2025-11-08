package utils

import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter

private val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")

fun leerFecha(mensaje: String): LocalDate {
    while (true) {
        print("$mensaje ")
        val input = readLine()
        try {
            if (input != null) return LocalDate.parse(input, formatter)
        } catch (e: Exception) {
            println("Formato inválido. Use dd/MM/yyyy")
        }
    }
}

fun leerHora(mensaje: String): LocalTime {
    while (true) {
        print("$mensaje ")
        val input = readLine()?.trim()
        try {
            val t = LocalTime.parse(input)
            if (t in LocalTime.of(8,0)..LocalTime.of(16,0)) return t
            println("Fuera de horario (08:00–16:00).")
        } catch (_: Exception) {
            println("Hora inválida.")
        }
    }
}

fun calcularProximaVacunacion(ultima: LocalDate, especie: String): LocalDate {
    return if (especie.equals("perro", true)) ultima.plusYears(1)
    else if (especie.equals("gato", true)) ultima.plusMonths(6)
    else ultima.plusYears(2)
}
