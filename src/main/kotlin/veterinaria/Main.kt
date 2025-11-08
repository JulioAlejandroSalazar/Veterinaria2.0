package veterinaria

import model.*
import utils.*
import annotations.Promocionable
import kotlin.reflect.full.memberFunctions
import kotlin.reflect.full.memberProperties
import java.time.LocalDate
import java.time.LocalTime

fun main() {
    // listas principales
    val mascotas = mutableListOf<Mascota>()
    val consultas = mutableListOf<Consulta>()
    val veterinarios = mutableListOf<Veterinario>()

    // veterinarios pre-registrados
    veterinarios.add(Veterinario("Dr. Pérez", "Caninos", true))
    veterinarios.add(Veterinario("Dra. López", "Felinos", true))
    veterinarios.add(Veterinario("Dr. Soto", "Exóticos", true))

    // ejemplo de medicamentos
    val med1 = Medicamento("Antiparasitario", "50mg", 12000.0, esPromocionable = true)
    val med2 = Medicamento("Antibiótico", "250mg", 8000.0)
    val med3 = Medicamento("VacunaTri", "0.5ml", 20000.0, esPromocionable = true)
    val todosMedicamentos = listOf(med1, med2, med3)

    // definir periodo de promociones
    val promo = PromotionPeriod(LocalDate.now().minusDays(1), LocalDate.now().plusDays(30), 0.15)

    // ejemplo de usuarios y pedidos
    val usuario1 = Usuario("Juan Perez", "+56 (2) 123-4567", "juan@mail.com")
    val pedido1 = Pedido(usuario1)
    pedido1.agregar(med1, 2)
    pedido1.agregar(med2, 1)
    val pedido2 = Pedido(usuario1)
    pedido2.agregar(med3, 1)

    // aplicar descuento si algún medicamento está en promoción y dentro de rango
    val totalAntes = pedido1.calcularTotal()
    pedido1.productos().forEach { (med, _) ->
        if (med.esPromocionable && promo.estaEnPeriodo(LocalDate.now())) {
            println("Descuento aplicado a ${med.nombre} -> ${med.precio * promo.descuento}")
        }
    }

    println("\n=== PEDIDOS COMBINADOS ===")
    val pedidoCombinado = pedido1 + pedido2
    println(pedidoCombinado)

    // desestructuración de usuario y pedido
    val (nombre, correo, telefono) = usuario1
    println("\n=== DESERESTRUCTURACIÓN USUARIO ===")
    println("Nombre: $nombre | Correo: $correo | Tel: $telefono")

    val (usuarioPedido, productos, totalPedido) = pedidoCombinado
    println("\n=== DESERESTRUCTURACIÓN PEDIDO ===")
    println("Usuario: ${usuarioPedido.nombre} | Total: $totalPedido")
    productos.forEach { (med, qty) -> println("- ${med.nombre} x$qty") }

    println("\n=== MEDICAMENTOS PROMOCIONABLES (USANDO REFLECTION) ===")
    todosMedicamentos.forEach { med ->
        val kClass = med::class
        if (kClass.annotations.any { it is Promocionable } || med.esPromocionable) {
            println("- ${med.nombre} ${med.dosificacion}")
        }
    }

    println("\n=== MIEMBROS DE LA CLASE Medicamento ===")
    listarMiembros(Medicamento::class)

    println("\n=== VALIDACIÓN DE IGUALDAD DE OBJETOS ===")
    val medDup = Medicamento("Antiparasitario", "50mg", 15000.0)
    println("med1 == medDup ? ${med1 == medDup}") // true por nombre + dosificación
    val userDup = Usuario("Juan Perez", "+56 (2) 000-0000", "juan@mail.com")
    println("usuario1 == userDup ? ${usuario1 == userDup}") // true por nombre + correo

    // flujo principal del sistema
    println("\n=== SISTEMA DE GESTIÓN VETERINARIA ===")
    while (true) {
        println(
            """
            |1. Registrar dueño y mascota
            |2. Registrar consulta
            |3. Ver informe de consultas
            |4. Salir
            |Seleccione una opción:
            """.trimMargin()
        )
        when (leerEntero("")) {
            1 -> registrarMascota(mascotas)
            2 -> registrarConsulta(mascotas, consultas, veterinarios)
            3 -> generarInforme(consultas)
            4 -> {
                println("Hasta luego")
                return
            }
            else -> println("Opción inválida.")
        }
    }
}

// ----- FUNCIONES PRINCIPALES -----

fun registrarMascota(mascotas: MutableList<Mascota>) {
    val nombreDueño = leerTexto("Nombre del dueño:")
    val telefono = formatearTelefono(leerTexto("Teléfono:"))
    val correo = solicitarCorreoInteractivo()
    val dueño = Dueño(nombreDueño, telefono, correo)

    val nombreMascota = leerTexto("Nombre de la mascota:")
    val especie = leerTexto("Especie:")
    val edad = leerEntero("Edad:")
    val fechaUltimaVacuna = leerFecha("Última fecha de vacunación (dd/MM/yyyy):")

    val mascota = Mascota(nombreMascota, especie, edad, dueño, fechaUltimaVacuna)
    mascotas.add(mascota)
    println("\n${mascota.mostrarInformacion()}")
}

fun registrarConsulta(
    mascotas: List<Mascota>,
    consultas: MutableList<Consulta>,
    veterinarios: List<Veterinario>
) {
    if (mascotas.isEmpty()) {
        println("No hay mascotas registradas.")
        return
    }

    val nombreMascota = leerTexto("Ingrese el nombre de la mascota:")
    val mascota = mascotas.find { it.nombre.equals(nombreMascota, true) } ?: run {
        println("Mascota no encontrada."); return
    }

    println("Veterinarios disponibles:")
    veterinarios.filter { it.disponible }.forEach { println("- ${it.nombre} (${it.especialidad})") }

    val nombreVet = leerTexto("Seleccione veterinario:")
    val veterinario = veterinarios.find { it.nombre.equals(nombreVet, true) && it.disponible } ?: run {
        println("Veterinario no disponible o no encontrado."); return
    }

    val motivo = leerTexto("Motivo de la consulta:")
    val costo = leerDouble("Costo base de la consulta:")

    val fechaConsulta = leerFecha("Ingrese la fecha de la consulta (dd/MM/yyyy):")
    val horaConsulta = leerHora("Ingrese la hora de la consulta (HH:mm):")

    if (fechaConsulta.isBefore(LocalDate.now())) {
        println("La fecha no puede ser anterior a hoy.")
        return
    }

    val consulta = Consulta(mascota, veterinario, fechaConsulta, horaConsulta, motivo, costo)

    if (asignar(veterinario, consulta)) {
        consultas.add(consulta)
        println("\nConsulta registrada y asignada correctamente")
        println(consulta.generarResumen())
    } else {
        println("No se pudo asignar la consulta.")
    }
}

fun generarInforme(consultas: List<Consulta>) {
    if (consultas.isEmpty()) {
        println("No hay consultas registradas.")
        return
    }
    println("\n=== INFORME DE CONSULTAS ===")
    consultas.forEach { c ->
        val d = c.mascota.dueño
        println(
            """
            Dueño: ${d.nombre} | Tel: ${d.telefono} | Correo: ${d.correo}
            Mascota: ${c.mascota.nombre} (${c.mascota.especie})
            Motivo: ${c.motivo}
            Estado: ${c.estado}
            Costo final: ${c.calcularCostoFinal()}
            ---------------------------
            """.trimIndent()
        )
    }
}

// ----- REFLECTION UTILS -----
fun listarMiembros(kclass: kotlin.reflect.KClass<*>) {
    println("\n=== Miembros de ${kclass.simpleName} ===")
    println("Propiedades:")
    kclass.memberProperties.forEach { println(" - ${it.name}: ${it.returnType}") }
    println("Funciones:")
    kclass.memberFunctions.forEach { println(" - ${it.name}()") }
}
