package biblioteca;

import java.util.List;

// Aluno 5 - Testes e Integração
public class Main {

	public static void main(String[] args) {
		
		Biblioteca biblioteca = new Biblioteca();
		
		// Criação de Livros
		Livro livro1 = new Livro("Java para Iniciantes", "João Silva", 2020);
		Livro livro2 = new Livro("Programação Orientada a Objetos", "Maria Santos", 2022);
		Livro livro3 = new Livro("Java Avançado", "João Silva", 2023);
		
		// Tentativa de livro duplicado (mesmo título)
		Livro livroDuplicado = new Livro("Java para Iniciantes", "Autor Qualquer", 2024);
		
		// --- Teste de Adicionar Livros (com Exceção) ---
		System.out.println("--- 1. Adicionando Livros ---");
		try {
			biblioteca.adicionarLivro(livro1);
			System.out.println("Adicionado: " + livro1.getTitulo());
			
			biblioteca.adicionarLivro(livro2);
			System.out.println("Adicionado: " + livro2.getTitulo());
			
			biblioteca.adicionarLivro(livro3);
			System.out.println("Adicionado: " + livro3.getTitulo());
			
			// Tentativa de adicionar o duplicado - Deve lançar exceção
			biblioteca.adicionarLivro(livroDuplicado);
			System.out.println("ERRO! Este livro não deveria ter sido adicionado.");
			
		} catch (LivroDuplicadoException e) {
			// Captura da exceção personalizada [cite: 51, 94]
			System.err.println("Exceção Tratada: " + e.getMessage());
		}
		
		System.out.println("\n-------------------------------------");
		
		// --- Teste de Buscar Livro por Título ---
		System.out.println("--- 2. Buscando Livro por Título ---");
		Livro encontrado = biblioteca.buscarLivroPorTitulo("Programação Orientada a Objetos");
		if (encontrado != null) {
			System.out.println("Livro encontrado: " + encontrado);
		} else {
			System.out.println("Livro não encontrado.");
		}
		
		// --- Teste de Listar Livros por Autor ---
		System.out.println("\n--- 3. Listando Livros por Autor ---");
		String autorBusca = "João Silva";
		List<Livro> livrosJoao = biblioteca.listarLivrosPorAutor(autorBusca);
		
		if (livrosJoao.isEmpty()) {
			System.out.println("Não há livros para o autor " + autorBusca);
		} else {
			System.out.println("Livros de " + autorBusca + ":");
			for (Livro livro : livrosJoao) {
				System.out.println("- " + livro);
			}
		}
	}
}