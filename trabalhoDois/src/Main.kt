fun main() {

    print("Digite o primeiro número: ")
    val numero1 = readLine()!!.toDouble()

    print("Digite o segundo número: ")
    val numero2 = readLine()!!.toDouble()

    println("Escolha a operação: ")
    println("1 - Adição")
    println("2 - Subtração")
    println("3 - Multiplicação")
    println("4 - Divisão")

    val opcao = readLine()!!.toInt()

    val resultado = when (opcao) {
        1 -> numero1 + numero2
        2 -> numero1 - numero2
        3 -> numero1 * numero2
        4 -> numero1 / numero2
        else -> {
            println("Opção inválida!")
            return
        }
    }

    println("Resultado: $resultado")
}