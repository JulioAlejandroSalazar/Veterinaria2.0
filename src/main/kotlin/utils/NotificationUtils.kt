package utils

import model.Consulta
import model.EstadoConsulta
import model.Veterinario
import java.time.LocalDate

fun enviarRecordatorios(consultas: List<Consulta>) {
    val hoy = LocalDate.now()
    val pendientes = consultas.filter { it.estado == EstadoConsulta.PENDIENTE && it.fecha.isBefore(hoy.plusDays(7)) }

    if (pendientes.isEmpty()) {
        println("No hay recordatorios pendientes.")
    } else {
        println("\n=== Recordatorios ===")
        pendientes.forEach {
            val correo = it.mascota.dueño.correo
            correo.let { email ->
                println("Recordatorio enviado a $email por consulta de ${it.mascota.nombre} (${it.motivo})")
            }
        }
    }
}

fun asignar(vet: Veterinario, consulta: Consulta): Boolean {
    return if (vet.disponible(consulta.hora, consulta.fecha)) {
        vet.asignarConsulta(consulta)
        true
    } else {
        println("El veterinario ${vet.nombre} no está disponible en esa fecha y hora.")
        false
    }
}

