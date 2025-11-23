package biblioteca;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Biblioteca {
	
	
	private Map<String, Set<Livro>> colecaoLivros;
	
	public Biblioteca() {
		this.colecaoLivros = new HashMap<>();
	}
	

	public void adicionarLivro(Livro novoLivro) throws LivroDuplicadoException {
		
		
		if (buscarLivroPorTitulo(novoLivro.getTitulo()) != null) {
			
			throw new LivroDuplicadoException(novoLivro.getTitulo()); 
		}
		
		String autor = novoLivro.getAutor();
		
		
		Set<Livro> livrosDoAutor = colecaoLivros.computeIfAbsent(autor, k -> new HashSet<>());
		
		
		livrosDoAutor.add(novoLivro);
	}
	
	
	public Livro buscarLivroPorTitulo(String titulo) {
		
		for (Set<Livro> livros : colecaoLivros.values()) {
			for (Livro livro : livros) {
				
				if (livro.getTitulo().equalsIgnoreCase(titulo)) {
					return livro;
				}
			}
		}
		return null;
	}
	
	public List<Livro> listarLivrosPorAutor(String autor) {
		
		Set<Livro> livros = colecaoLivros.getOrDefault(autor, new HashSet<>());
		
		
		return new ArrayList<>(livros); 
	}
}