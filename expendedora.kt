//Maquina expendedora
//Wea fea q hice para practicar :VXD
fun main() {
    println("==MACHINE==")
    println("1 - Galleta   - $3.00")
    println("2 - Chocolate - $5.00")
    println("3 - Agua      - $2.00")
    println("4 - Caramelos - $1.00")
    
    println("Escoga el producto:")
    var codigo = readln()

    var machine = when (codigo) {
        "1" -> {
            println("Galleta")
            println("Ingrese su monto")
            var valor = readln().toInt()
            if (valor < 3) {
                println("No tienes suficiente dinero")
            } else {
                var vuelto = valor - 3
                println("¡Galleta comprada!")
                println("¡Su vuelto es de $vuelto soles")
            }
        }

        "2" -> {
            println("Chocolate")
            println("Ingrese su monto")
            var valor = readln().toInt()
            if (valor < 5) {
                println("No tienes suficiente dinero")
            } else {
                var vuelto = valor - 5
                println("¡Chocolate comprado!")
                println("¡Su vuelto es de $vuelto soles")
            }
        }

        "3" -> {
            println("Agua")
            println("Ingrese su monto")
            var valor = readln().toInt()
            if (valor < 2) {
                println("No tienes suficiente dinero")
            } else {
                var vuelto = valor - 2
                println("¡Agua comprada!")
                println("¡Su vuelto es de $vuelto soles")
            }
        }

        "4" -> {
            println("Caramelos")
            println("Ingrese su monto")
            var valor = readln().toInt()
            if (valor < 1) {
                println("No tienes suficiente dinero")
            } else {
                var vuelto = valor - 1
                println("¡Caramelos comprados!")
                println("¡Su vuelto es de $vuelto soles")
            }
        }
        
        else -> "Error"
    }
}