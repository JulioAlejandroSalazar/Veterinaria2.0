package utils

import model.Medicamento
import java.time.LocalDate

// periodo de promociones
data class PromotionPeriod(val desde: LocalDate, val hasta: LocalDate, val descuento: Double) {
    fun estaEnPeriodo(fecha: LocalDate): Boolean {
        return fecha in desde..hasta
    }
}

// lista medicamentos promocionables (ya no usamos reflection ni anotaciones)
fun listarPromocionables(medicamentos: List<Medicamento>) {
    println("Medicamentos promocionables:")
    medicamentos.forEach { med ->
        if (med.esPromocionable) {
            println(" - ${med.nombre} ${med.dosificacion}")
        }
    }
}
