package utils

import java.util.regex.Pattern

// valida correo con regex estándar (nombre@dominio.ext)
fun validarCorreo(email: String): Boolean {
    val regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}\$"
    return Pattern.compile(regex).matcher(email).matches()
}

fun solicitarCorreoInteractivo(): String {
    while (true) {
        println("Ingrese correo electrónico:")
        val entrada = readLine() ?: ""
        if (validarCorreo(entrada)) return entrada
        println("Correo inválido. Intente nuevamente.")
    }
}

fun formatearTelefono(raw: String, defaultCountryCode: String = "56"): String {
    // extraer solo dígitos
    val digits = raw.filter { it.isDigit() }

    val d = when (digits.length) {
        8 -> defaultCountryCode + digits  // asume número sin indicativo de ciudad ni 9 inicial
        9 -> defaultCountryCode + digits  // asume móvil con 9 inicial
        10 -> digits                     // ya incluye código de país
        else -> defaultCountryCode + digits.takeLast(9) // cualquier caso extraño
    }

    val country = d.substring(0, 2)
    val first = d.substring(2, 3)       // primer dígito del móvil (9)
    val part1 = d.substring(3, 7)       // primeros 4 dígitos
    val part2 = d.substring(7)          // últimos 4 dígitos

    return "+$country $first $part1 $part2"
}


// valida cantidad en rango 1..100
fun validarCantidadEnRango(cantidad: Int): Boolean {
    return cantidad in 1..100
}


fun leerCantidad(mensaje: String): Int {
    while (true) {
        print("$mensaje ")
        val input = readLine()?.toIntOrNull()
        if (input != null && validarCantidadEnRango(input)) return input
        println("Cantidad inválida. Debe estar entre 1 y 100.")
    }
}

