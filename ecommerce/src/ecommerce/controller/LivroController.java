package ecommerce.controller;

import java.util.ArrayList;
import java.util.List;

import ecommerce.model.Livro;
import ecommerce.repository.LivroRepository;

public class LivroController implements LivroRepository {

    private List<Livro> listaLivros = new ArrayList<>();
    int id = 0;

    @Override
    public void listarTodos() {
        for (var produto : listaLivros) {
            produto.visualizar();
        }
    }

    @Override
    public void cadastrar(Livro produto) {
        listaLivros.add(produto);
        System.out.println("\n🎉 Livro cadastrado com sucesso!");
    }

    @Override
    public void atualizar(Livro produto) {
        var buscarProduto = buscarNaCollection(produto.getId());

        if (buscarProduto != null) {
            listaLivros.set(listaLivros.indexOf(buscarProduto), produto);
            System.out.printf("\n✅ O Livro ID %d foi atualizado com sucesso!%n", produto.getId());
        } else {
            System.out.printf("\n⚠️ O Livro ID %d não foi encontrado!%n", produto.getId());
        }
    }

    @Override
    public void procurarPorId(int id) {
        var produto = buscarNaCollection(id);

        if (produto != null) {
            produto.visualizar();
        } else {
            System.out.printf("\n⚠️ O Livro ID %d não foi encontrado!%n", id);
        }
    }

    @Override
    public void deletar(int id) {
        var produto = buscarNaCollection(id);

        if (produto != null) {
            if (listaLivros.remove(produto)) {
                System.out.printf("\n🗑️ O Livro ID %d foi deletado com sucesso!%n", id);
            }
        } else {
            System.out.printf("\n⚠️ O Livro ID %d não foi encontrado!%n", id);
        }
    }
    

    // Métodos Auxiliares
    public int gerarId() {
        return ++id;
    }

    public Livro buscarNaCollection(int id) {
        for (var produto : listaLivros) {
            if (produto.getId() == id) {
                return produto;
            }
        }
        return null;
    }
}