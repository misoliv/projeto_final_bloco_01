package ecommerce.model;

public class LivrosImportados extends Produto {

	private String pais;
	
	public LivrosImportados(int id, String nome, float preco, int tipo, int quantidade, String pais) {
		super(id, nome, preco, tipo, quantidade);
		this.pais = pais;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	@Override
	public void visualizar() {
		super.visualizar();
		System.out.printf("País: %s%n", this.pais);
        System.out.println("------------------------------------------------------------");
	}
}

