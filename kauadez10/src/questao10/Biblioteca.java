package questao10;

import java.util.ArrayList;
import java.util.List;
public class Biblioteca {

	private List <Livro> livros = new ArrayList <>();
	public void adicionarLivro (Livro livro) {
		livros.add(livros);
	}
	
	
	public Livro buscarPorTitulo (String titulo) {
		for(Livro livro : livro) {
			if (livro.getTitulo().equalsIgnoreCase(titulo)) {
				return livro;
			}
		}
		return null;
	}
	
	public List <Livro> getLivros(){
		return livros;
	}
}
