package questao2;

public class Produto {
	
	private String nome; 
	private double preco;
	private int quantidade;
	public Produto(String nome, double preco, int quantidade) {
		this.nome = nome;
		this.preco = preco;
		this.quantidade = quantidade; 
	}
	
	public double valorTotalEstoque() {
		return preco * quantidade;	
	}
	
	public void adicionar(int qtd) {
		quantidade += qtd;	
	}
	
	public void remover(int qtd) {
		if (qtd <= quantidade) {
			quantidade -=qtd;
		}
	}
	
	public String getNome() {
		return nome;	
	}
	
	public double getPreco() {
		return preco;
	}
	
	public int getQuantidade() {
		return quantidade;
	}
}
