package biblioteca;

// Aluno 2 - Exceção Personalizada
public class LivroDuplicadoException extends Exception {

	// Exceção personalizada para quando um livro já estiver na biblioteca [cite: 79, 83]
	public LivroDuplicadoException(String titulo) {
		super("O livro com o título '" + titulo + "' já está cadastrado na biblioteca.");
	}
}
