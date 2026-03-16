package com.example.atividade

import java.util.Scanner

/**
 * Projeto: Introdução ao Desenvolvimento com Kotlin
 * Tema: Cadastro de Produtos (Console + POO + Scanner)
 *
 * Requisitos cobertos:
 * 1) Classe de modelo (data class Produto)
 * 2) Estrutura de lista para gerenciar objetos (encapsulada no CRUD)
 * 3) Funcionalidades: Cadastrar, Listar, Pesquisar, Alterar, Remover, Finalizar
 * 4) Uso de Null Safety (Double? + safe calls)
 * 5) Uso de Elvis Operator ( ?: )
 * 6) POO (classe abstrata Crud<T> + ProdutoCRUD com encapsulamento da lista)
 * 7) Validações (nome obrigatório, parsing seguro)
 * 8) Interação com usuário usando Scanner
 */
data class Produto(
    val id: Int,
    val nome: String,
    val preco: Double?
)

interface ProdutoRepository {
    fun add(nome: String, preco: Double?): Produto
    fun all(): List<Produto>
    fun findById(id: Int): Produto?
    fun findByName(nome: String): List<Produto>
    fun update(id: Int, nome: String? = null, preco: Double? = null): Produto?
    fun remove(id: Int): Boolean
    fun count(): Int
}

class InMemoryProdutoRepository : ProdutoRepository {
    private val itens = mutableListOf<Produto>()
    private var nextId = 1

    override fun add(nome: String, preco: Double?): Produto {
        val novo = Produto(nextId++, nome, preco)
        itens.add(novo)
        return novo
    }

    override fun all(): List<Produto> = itens.toList()

    override fun findById(id: Int): Produto? = itens.firstOrNull { it.id == id }

    override fun findByName(nome: String): List<Produto> =
        itens.filter { it.nome.contains(nome, ignoreCase = true) }

    override fun update(id: Int, nome: String?, preco: Double?): Produto? {
        val idx = itens.indexOfFirst { it.id == id }
        if (idx == -1) return null
        val atual = itens[idx]
        val atualizado = atual.copy(
            nome = nome?.takeIf { it.isNotBlank() } ?: atual.nome,
            preco = preco ?: atual.preco
        )
        itens[idx] = atualizado
        return atualizado
    }

    override fun remove(id: Int): Boolean = itens.removeIf { it.id == id }

    override fun count(): Int = itens.size
}

class ConsoleUI(
    private val repo: ProdutoRepository,
    private val scanner: Scanner
) {
    fun start() {
        if (!telaInicial()) {
            println("Saindo...")
            return
        }
        loopMenu()
    }

    private fun loopMenu() {
        var opcao: Int
        do {
            println()
            println("=========== MENU DE PRODUTOS ===========")
            println("1 - Cadastrar")
            println("2 - Listar")
            println("3 - Pesquisar por nome")
            println("4 - Alterar")
            println("5 - Remover")
            println("6 - Finalizar")

            opcao = lerInt("Escolha uma opcao: ")

            when (opcao) {
                1 -> cadastrar()
                2 -> listar()
                3 -> pesquisar()
                4 -> alterar()
                5 -> remover()
                6 -> println("Finalizando... Obrigado por usar o sistema.")
                else -> println("Opcao invalida. Tente novamente.")
            }
        } while (opcao != 6)
    }

    private fun telaInicial(): Boolean {
        println("====================================")
        println("   Bem-vindo a Loja Pixel Games")
        println("====================================")
        println("1 - Entrar")
        println("2 - Sair")
        return when (lerInt("Escolha uma opcao: ")) {
            1 -> true
            2 -> false
            else -> {
                println("Opcao invalida")
                telaInicial()
            }
        }
    }

    private fun cadastrar() {
        println()
        println("--- CADASTRAR PRODUTO ---")

        val nome = lerNaoVazio("Digite o nome do produto: ")
        val preco = lerPreco("Digite o preco do produto: ")

        val novo = repo.add(nome, preco)
        println("Cadastrado: ${formatProduto(novo)}")
    }

    private fun listar() {
        val itens = repo.all()
        if (itens.isEmpty()) {
            println("Nao ha produtos")
            return
        }
        println()
        println("--- LISTA DE PRODUTOS ---")
        itens.forEach { println(formatProduto(it)) }
        println("Total: ${repo.count()}")
    }

    private fun pesquisar() {
        val termo = lerNaoVazio("Digite um nome para buscar: ")
        val resultados = repo.findByName(termo)
        if (resultados.isEmpty()) {
            println("Nenhum produto encontrado")
            return
        }
        println()
        println("--- RESULTADOS ---")
        resultados.forEach { println(formatProduto(it)) }
    }

    private fun alterar() {
        println()
        println("--- ALTERAR PRODUTO ---")
        val id = lerInt("Digite o id do produto: ")

        val atual = repo.findById(id)
        if (atual == null) {
            println("Produto nao encontrado")
            return
        }

        println("Nome atual: ${atual.nome}")
        val novoNome = lerOpcional("Novo nome (vazio para manter): ")

        val precoAtual = atual.preco?.let { "R$ %.2f".format(it) } ?: "sem preco"
        println("Preco atual: $precoAtual")
        val novoPreco = lerPrecoOpcional("Novo preco (vazio para manter): ")

        val atualizado = repo.update(id, nome = novoNome, preco = novoPreco)
        println("Atualizado: ${formatProduto(atualizado!!)}")
    }

    private fun remover() {
        val id = lerInt("Informe o id para remover: ")
        val ok = repo.remove(id)
        if (ok) println("Item removido") else println("Nao existe item com o id $id")
    }

    private fun lerInt(prompt: String): Int {
        while (true) {
            print(prompt)
            val txt = scanner.nextLine().trim()
            val n = txt.toIntOrNull()
            if (n != null) return n
            println("Entrada invalida. Digite um numero inteiro.")
        }
    }

    private fun lerNaoVazio(prompt: String): String {
        while (true) {
            print(prompt)
            val s = scanner.nextLine()
            if (s.isNotBlank()) return s.trim()
            println("Valor invalido. Nao pode ser vazio.")
        }
    }

    private fun lerPreco(prompt: String): Double? {
        while (true) {
            print(prompt)
            val s = scanner.nextLine().trim()
            val valor = s.replace(',', '.').toDoubleOrNull()
            if (valor != null) return valor
            println("Preco invalido. Exemplo: 99.90")
        }
    }

    private fun lerPrecoOpcional(prompt: String): Double? {
        print(prompt)
        val s = scanner.nextLine().trim()
        if (s.isBlank()) return null
        val valor = s.replace(',', '.').toDoubleOrNull()
        if (valor == null) {
            println("Valor invalido. Preco mantido.")
            return null
        }
        return valor
    }

    private fun lerOpcional(prompt: String): String? {
        print(prompt)
        val s = scanner.nextLine()
        return s.takeIf { it.isNotBlank() }?.trim()
    }

    private fun formatProduto(p: Produto): String {
        val precoFmt = p.preco?.let { "R$ %.2f".format(it) } ?: "sem preco"
        return "ID: ${p.id} | Nome: ${p.nome} | Preco: $precoFmt"
    }
}

fun main() {
    val scanner = Scanner(System.`in`)
    val repo = InMemoryProdutoRepository()
    val ui = ConsoleUI(repo, scanner)
    ui.start()
}