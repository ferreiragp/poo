package biblioteca;

public class LivroDuplicadoException extends Exception {

	
	public LivroDuplicadoException(String titulo) {
		super("O livro com o título '" + titulo + "' já está cadastrado na biblioteca.");
	}
}
