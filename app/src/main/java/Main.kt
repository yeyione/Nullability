

fun main(){

    //==============================================
    //Ejercicio 1 - username

    val username : String? = "jennifer"
    if(username != null)
        println("Bienvenido $username")

    else
    println("Bienvenido, usuario invitado")

    //==============================================
    //Ejercicio 2 - Mensaje

    val mensaje: String? = "Hola"
    if (mensaje != null)
        println("el mensaje tiene ${mensaje?.length} caracteres")
    else
        println("Mensaje no disponible")

    //==============================================
    //Ejercicio 3 - Email

    val email: String? = "estrada@gmail.com" // Variable recibe valor o valor nulo
    if (email != null)
        println("Email: $email") // Imprime el valor de la variable
    else
        println("email ?: Correo no registrado") // Si no imprime el valor null
}
