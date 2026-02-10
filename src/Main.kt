//ejer_1
fun diaSemana(numero: Int): String {

    return when (numero) {
        1 -> "Lunes"
        2 -> "Martes"
        3 -> "Miércoles"
        else -> "Día inválido"
    }
}

 fun main() {
    println(diaSemana(1)) // Lunes
    println(diaSemana(3)) // Miércoles
    println(diaSemana(5)) // Día inválido

     println(calificacionSimple(10)) // Excelente
     println(calificacionSimple(7))  // Reprobado

     println(semaforo("verde")) // Avanza
     println(semaforo("azul"))  // Color inválido

         println(tipoUsuario("admin")) // Acceso total
         println(tipoUsuario("root"))  // Rol desconocido

}

//ejerc2
fun calificacionSimple(nota: Int): String {

    return when (nota) {
        10 -> "Excelente"
        9 -> "Muy bien"
        8 -> "Bien"
        else -> "Reprobado"
    }
}


//3
fun semaforo(color: String): String {

    return when (color) {
        "rojo" -> "Alto"
        "amarillo" -> "Precaución"
        "verde" -> "Avanza"
        else -> "Color inválido"
    }
}



//4
fun tipoUsuario(rol: String): String {

    return when (rol) {
        "admin" -> "Acceso total"
        "user" -> "Acceso limitado"
        "invitado" -> "Solo lectura"
        else -> "Rol desconocido"
    }
}

//5

fun contar() {
    for (i in 1..5) {
        println(i)
    }
}
//6
fun repetirMensaje() {
    for (i in 1..3) {
        println("Hola Kotlin")
    }
}

//7
fun recorrerNombres() {
    val nombres = arrayOf("Ana", "Luis", "Carlos")

    for (nombre in nombres) {
        println(nombre)
    }
}

//8
fun mostrarIndices() {
    val numeros = arrayOf(10, 20, 30)

    for (i in 0 until numeros.size) {
        println("Índice $i")
    }
}

