package ecommerce.model;

public abstract class Produto {

	//Atributos da Classe
		
	private int id;
    private String nome;
    private float preco;
    private int tipo;
    private int quantidade;
    
	public Produto(int id, String nome, float preco, int tipo, int quantidade) {
		this.id = id;
		this.nome = nome;
		this.preco = preco;
		this.tipo = tipo;
		this.quantidade = quantidade;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public float getPreco() {
		return preco;
	}

	public void setPreco(float preco) {
		this.preco = preco;
	}

	public int gettipo() {
		return tipo;
	}

	public void settipo(int tipo) {
		this.tipo = tipo;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}
    
    public void visualizar() {
    	
    String tipo = "";
    
    switch (this.tipo) {
        case 1 -> tipo = "Livros Nacionais";
        case 2 -> tipo = "Livros Importados";
        default -> tipo = "Desconhecido";
        }

        System.out.println("------------------------------------------------------------");
    	System.out.println("Dados do Produto:");
    	System.out.println("------------------------------------------------------------");
        System.out.printf("ID: %d%n", this.id);
        System.out.printf("Produto: %s%n", this.nome);
        System.out.printf("Preço: R$ %.2f%n", this.preco);
        System.out.printf("Categoria: %s%n", tipo);
        System.out.printf("Quantidade em estoque: %d%n", this.quantidade);

    }
}

