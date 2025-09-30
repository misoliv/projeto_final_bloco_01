package ecommerce.repository;

import ecommerce.model.Livro;

public interface LivroRepository {

	// Métodos do CRUD
	
	public void listarTodos();
	public void cadastrar(Livro produto);
	public void atualizar(Livro produto);
	public void procurarPorId(int numero);
	public void deletar(int numero);
}
