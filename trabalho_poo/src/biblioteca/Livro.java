package biblioteca;

import java.util.Objects;

// Aluno 1 - Classe Livro
public class Livro {
	
	private String titulo;
	private String autor;
	private int anoPublicacao;
	
	// Construtor
	public Livro(String titulo, String autor, int anoPublicacao) {
		this.titulo = titulo;
		this.autor = autor;
		this.anoPublicacao = anoPublicacao;
	}
	
	// Getters e Setters (Encapsulamento)
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public String getAutor() {
		return autor;
	}
	public void setAutor(String autor) {
		this.autor = autor;
	}
	public int getAnoPublicacao() {
		return anoPublicacao;
	}
	public void setAnoPublicacao(int anoPublicacao) {
		this.anoPublicacao = anoPublicacao;
	}
	
	// Implementação obrigatória para garantir unicidade em Set (Aluno 1)
	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		Livro livro = (Livro) o;
		// A unicidade é garantida apenas pelo TÍTULO [cite: 65]
		return Objects.equals(titulo.toLowerCase(), livro.titulo.toLowerCase()); 
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(titulo.toLowerCase());
	}
	
	@Override
	public String toString() {
		return "Título: " + titulo + ", Autor: " + autor + ", Ano: " + anoPublicacao;
	}
}
