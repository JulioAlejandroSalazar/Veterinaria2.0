# 🐾 Sistema de Gestión Veterinaria

## 📌 Descripción
Este proyecto es una aplicación **Kotlin** de consola que permite gestionar una veterinaria, incluyendo:

- Registro de **dueños y mascotas**.
- Registro de **consultas veterinarias** con asignación automática de veterinarios disponibles.
- Gestión de **medicamentos**, incluyendo identificación de productos promocionables mediante anotaciones.
- Cálculo de dosis según peso y edad de la mascota.
- Aplicación de **rangos y validaciones** (cantidad de productos, fechas de consulta y promociones).
- Uso de **reflection** para listar dinámicamente los métodos y propiedades de las clases.
- **Sobrecarga de operadores**:
    - `+` para combinar pedidos.
    - `==` para comparar medicamentos por nombre y dosificación.
- **Desestructuración** de objetos `Cliente` y `Pedido`.
- Validación de **igualdad de objetos** (`equals` y `hashCode`) para evitar duplicados.
- Formateo de teléfonos y validación de correos electrónicos mediante regex.

El programa está diseñado para ejecutarse en consola y mostrar un flujo interactivo de registro y consulta.

---

## 🛠 Tecnologías
- Kotlin 1.9+
- Gradle como sistema de compilación
- Java 8+ para la ejecución

---

## ⚡ Funcionalidades principales

1. **Registro de Dueños y Mascotas**
    - Solicita nombre, correo y teléfono (formateado automáticamente: `+56 9 XXXX XXXX`).
    - Valida correos mediante regex.
    - Calcula fecha próxima de vacunación según especie y edad.

2. **Registro de Consultas**
    - Selección de veterinario disponible.
    - Validación de fecha y hora dentro del horario permitido (08:00–16:00).
    - Cálculo del costo final considerando edad de la mascota.
    - Envío de recordatorios para consultas pendientes.

3. **Gestión de Medicamentos y Pedidos**
    - Identificación de medicamentos promocionables usando la anotación `@Promocionable`.
    - Creación de pedidos con **sobrecarga del operador `+`** para combinar productos.
    - Comparación de medicamentos con **sobrecarga del operador `==`** y métodos `equals`/`hashCode`.
    - Validación de cantidad de productos dentro del rango permitido (1–100).

4. **Reflection**
    - Listado dinámico de propiedades y métodos de cualquier clase (`Usuario`, `Medicamento`, `Pedido`) usando reflection.

5. **Desestructuración**
    - Permite obtener directamente atributos de `Usuario` y `Pedido` en variables individuales.

6. **Resumen en consola**
    - Pedidos combinados.
    - Información de cliente desestructurado.
    - Medicamentos promocionables.
    - Validación de igualdad de objetos.
    - Flujo completo de registro y consultas.


