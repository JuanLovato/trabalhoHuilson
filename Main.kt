// Importa uma biblioteca para gerar números aleatórios
import kotlin.random.Random

// =======================
// CLASSE PILOTO
// =======================

// Classe = modelo de objeto
class Piloto(

    // Nome do piloto (texto)
    var nome: String,

    // Idade (número inteiro)
    var idade: Int,

    // Habilidade (quanto maior, melhor)
    var habilidade: Int // 0 a 100

)

// =======================
// CLASSE CARRO
// =======================

class Carro(

    // Nome/modelo do carro
    var modelo: String,

    // Velocidade máxima
    var velocidade: Int,

    // Aceleração
    var aceleracao: Int,

    // Freio
    var freio: Int,

    // Combustível disponível
    var tanque: Int,

    // Consumo de combustível
    var consumo: Int,

    // Resistência do carro
    var resistencia: Int,

    // Cada carro tem um piloto
    var piloto: Piloto
) {

    // Distância que o carro já percorreu
    var distanciaPercorrida = 0

    // Função que simula o carro correndo
    fun correr() {

        // Soma atributos + habilidade do piloto
        val desempenho = velocidade + aceleracao + piloto.habilidade

        // Número aleatório de desgaste (0 até 19)
        val desgaste = Random.nextInt(0, 20)

        // Atualiza a distância percorrida
        distanciaPercorrida += (desempenho / 10) - desgaste

        // Se ficar negativo, volta pra 0
        if (distanciaPercorrida < 0) {
            distanciaPercorrida = 0
        }
    }
}

// =======================
// CLASSE PISTA
// =======================

class Pista(

    // Nome da pista
    var nome: String,

    // Quantidade de voltas
    var voltas: Int,

    // Clima da corrida
    var clima: String,

    // Lista de carros
    var carros: MutableList<Carro>
) {

    // Função que inicia a corrida
    fun iniciarCorrida() {

        // O $ serve para colocar variável dentro do texto
        println("🏁 Corrida iniciada na pista $nome")

        println("Clima: $clima\n")

        // Loop das voltas
        for (volta in 1..voltas) {

            // Mostra a volta atual
            println("🔄 Volta $volta")

            // Percorre todos os carros
            for (carro in carros) {

                // Faz o carro correr
                carro.correr()

                // 🔥 EXPLICAÇÃO DO $
                // $variavel → quando é simples
                // ${expressão} → quando é objeto ou conta

                println("${carro.modelo} (${carro.piloto.nome}) -> ${carro.distanciaPercorrida}m")

                /*
                Explicando essa linha:

                ${carro.modelo} → pega o modelo do carro
                ${carro.piloto.nome} → pega o nome do piloto
                ${carro.distanciaPercorrida} → pega a distância

                Usamos ${ } porque são atributos de objetos
                */
            }

            println("---------------------------")
        }

        // Mostra resultado final
        mostrarPlacar()
    }

    // Função que mostra o ranking
    fun mostrarPlacar() {

        println("\n🏆 PLACAR FINAL")

        // Ordena do maior para o menor (quem andou mais ganha)
        val ranking = carros.sortedByDescending { it.distanciaPercorrida }

        // withIndex pega posição + objeto
        for ((posicao, carro) in ranking.withIndex()) {

            // posicao + 1 porque começa do 0
            println("${posicao + 1}º lugar: ${carro.modelo} - Piloto: ${carro.piloto.nome} (${carro.distanciaPercorrida}m)")
        }
    }
}

// =======================
// FUNÇÃO PRINCIPAL
// =======================

fun main() {

    // ===================
    // CRIANDO PILOTOS
    // ===================

    val piloto1 = Piloto("João", 25, 80)
    val piloto2 = Piloto("Maria", 22, 90)
    val piloto3 = Piloto("Carlos", 30, 70)

    // ===================
    // CRIANDO CARROS
    // ===================

    val carro1 = Carro("Ferrari", 200, 80, 60, 50, 10, 90, piloto1)
    val carro2 = Carro("Lamborghini", 210, 85, 55, 50, 12, 85, piloto2)
    val carro3 = Carro("Porsche", 195, 75, 65, 50, 11, 88, piloto3)

    // Lista de carros
    val listaCarros = mutableListOf(carro1, carro2, carro3)

    // ===================
    // CRIANDO PISTA
    // ===================

    val pista = Pista("Interlagos", 5, "Ensolarado", listaCarros)

    // ===================
    // INICIANDO CORRIDA
    // ===================

    pista.iniciarCorrida()
}