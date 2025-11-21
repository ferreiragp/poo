package biblioteca;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Biblioteca {
	
	// Map<Autor, Set<Livros>> - A chave é o nome do autor e o valor é o conjunto de livros desse autor. 
	private Map<String, Set<Livro>> colecaoLivros;
	
	public Biblioteca() {
		this.colecaoLivros = new HashMap<>();
	}
	
	// Aluno 3 - Implementar adicionarLivro e buscarLivroPorTitulo
	
	/**
	 * Adiciona um livro à biblioteca. Verifica duplicidade antes.
	 * @param novoLivro O objeto Livro a ser adicionado.
	 * @throws LivroDuplicadoException Se um livro com o mesmo título já existir. [cite: 66]
	 */
	public void adicionarLivro(Livro novoLivro) throws LivroDuplicadoException {
		
		// 1. Verificar Duplicidade
		if (buscarLivroPorTitulo(novoLivro.getTitulo()) != null) {
			// Lançamento da exceção personalizada [cite: 92]
			throw new LivroDuplicadoException(novoLivro.getTitulo()); 
		}
		
		String autor = novoLivro.getAutor();
		
		// 2. Adicionar Livro ao Map (por autor)
		// Usa computeIfAbsent para criar um novo HashSet se o autor ainda não existir
		Set<Livro> livrosDoAutor = colecaoLivros.computeIfAbsent(autor, k -> new HashSet<>());
		
		// O Set garante a unicidade dos livros DENTRO do autor, mas a unicidade GERAL
		// está garantida pelo check inicial (buscarLivroPorTitulo)
		livrosDoAutor.add(novoLivro);
	}
	
	/**
	 * Busca um livro pelo seu título. [cite: 67]
	 * @param titulo O título do livro.
	 * @return O objeto Livro encontrado ou null se não for encontrado.
	 */
	public Livro buscarLivroPorTitulo(String titulo) {
		// Itera sobre todos os Sets de livros (valores do Map)
		for (Set<Livro> livros : colecaoLivros.values()) {
			for (Livro livro : livros) {
				// Compara ignorando caixa
				if (livro.getTitulo().equalsIgnoreCase(titulo)) {
					return livro;
				}
			}
		}
		return null;
	}
	
	// Aluno 4 - Implementar listarLivrosPorAutor
	
	/**
	 * Lista todos os livros de um determinado autor. [cite: 68]
	 * @param autor O nome do autor.
	 * @return Uma Lista (List) de Livros do autor ou uma lista vazia se não houver. [cite: 77]
	 */
	public List<Livro> listarLivrosPorAutor(String autor) {
		// Usa getOrDefault para retornar um conjunto vazio se o autor não estiver no Map
		Set<Livro> livros = colecaoLivros.getOrDefault(autor, new HashSet<>());
		
		// Retorna como List, conforme o requisito técnico [cite: 77]
		return new ArrayList<>(livros); 
	}
}