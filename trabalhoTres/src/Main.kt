fun main() {

    var caixa = 100100.0

    // Estoque: Nome -> (Preço, Quantidade)
    val estoque = mutableMapOf(
        "rtx 4090" to Pair(12000.0, 2),
        "rtx 4080" to Pair(9000.0, 3),
        "rtx 4070" to Pair(6000.0, 5),
        "rx 7900 xtx" to Pair(8000.0, 4),
        "rx 7600" to Pair(2500.0, 6)
    )

    while (true) {

        println("\n===== LOJA DE PLACAS DE VÍDEO =====")
        println("1 - Compra (adicionar mais unidades)")
        println("2 - Venda")
        println("3 - Estoque")
        println("4 - Financeiro")
        println("5 - Sair")
        print("Escolha uma opção: ")

        when (readLine()!!.toInt()) {

            // ================== COMPRA ==================
            1 -> {
                print("Nome da placa: ")
                val nome = readLine()!!.lowercase()

                if (estoque.containsKey(nome)) {

                    print("Quantidade comprada: ")
                    val quantidade = readLine()!!.toInt()

                    val produto = estoque[nome]!!
                    val preco = produto.first
                    val quantidadeAtual = produto.second

                    val custoTotal = preco * quantidade

                    if (caixa >= custoTotal) {
                        estoque[nome] = Pair(preco, quantidadeAtual + quantidade)
                        caixa -= custoTotal
                        println("Compra realizada com sucesso!")
                    } else {
                        println("Dinheiro insuficiente em caixa!")
                    }

                } else {
                    println("Produto não encontrado.")
                }
            }

            // ================== VENDA ==================
            2 -> {
                print("Nome da placa para vender: ")
                val nome = readLine()!!.lowercase()

                if (estoque.containsKey(nome)) {

                    print("Quantidade para vender: ")
                    val quantidadeVenda = readLine()!!.toInt()

                    val produto = estoque[nome]!!
                    val preco = produto.first
                    val quantidadeAtual = produto.second

                    if (quantidadeVenda <= quantidadeAtual) {

                        val valorVenda = preco * 1.05 * quantidadeVenda
                        caixa += valorVenda

                        val novaQuantidade = quantidadeAtual - quantidadeVenda

                        if (novaQuantidade > 0) {
                            estoque[nome] = Pair(preco, novaQuantidade)
                        } else {
                            estoque.remove(nome)
                        }

                        println("Venda realizada! Total recebido: R$%.2f".format(valorVenda))

                    } else {
                        println("Quantidade insuficiente em estoque.")
                    }

                } else {
                    println("Produto não encontrado.")
                }
            }

            // ================== ESTOQUE ==================
            3 -> {
                println("\n=== ESTOQUE ATUAL ===")

                if (estoque.isEmpty()) {
                    println("Estoque vazio.")
                } else {
                    estoque.forEach { (nome, dados) ->
                        val preco = dados.first
                        val quantidade = dados.second
                        println("Placa: $nome | Preço: R$%.2f".format(preco) + " | Quantidade: $quantidade")
                    }
                }
            }

            // ================== FINANCEIRO ==================
            4 -> {
                println("\n=== FINANCEIRO ===")
                println("Valor em caixa: R$%.2f".format(caixa))
            }

            5 -> {
                println("Encerrando sistema...")
                return
            }

            else -> println("Opção inválida!")
        }
    }
}