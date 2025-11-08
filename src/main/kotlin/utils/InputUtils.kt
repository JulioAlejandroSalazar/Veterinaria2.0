package utils

import java.util.Scanner

private val scanner = Scanner(System.`in`)

fun leerTexto(mensaje: String): String {
    print("$mensaje ")
    return scanner.nextLine().trim()
}

fun leerEntero(mensaje: String): Int {
    while (true) {
        print("$mensaje ")
        val input = scanner.nextLine()
        try {
            return input.toInt()
        } catch (e: NumberFormatException) {
            println("Ingrese un número válido.")
        }
    }
}

fun leerDouble(mensaje: String): Double {
    print("$mensaje ")
    return scanner.nextLine().toDouble()
}
