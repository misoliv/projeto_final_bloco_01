package ecommerce.model;

public class LivrosNacionais extends Produto {

	private String autor;
	
	public LivrosNacionais(int id, String nome, float preco, int tipo, int quantidade, String autor) {
		super(id, nome, preco, tipo, quantidade);
		this.autor = autor;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	@Override
	public void visualizar() {
		super.visualizar();
		System.out.printf("Autor: %s%n", this.autor);
        System.out.println("------------------------------------------------------------");
	}
}

