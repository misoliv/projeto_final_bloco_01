package ecommerce;

import java.util.InputMismatchException;
import java.util.Scanner;

import ecommerce.controller.LivroController;
import ecommerce.model.LivrosNacionais;
import ecommerce.model.Livro;
import ecommerce.model.LivrosImportados;
import ecommerce.util.Cores;


public class Menu {

    private static final Scanner leia = new Scanner(System.in);
    private static LivroController produtoController = new LivroController();

    
    public static void main(String[] args) {

        int opcao;
        
        criarProdutosTeste();
       		
        while (true) {

        System.out.println(Cores.TEXT_CYAN + Cores.ANSI_BLACK_BACKGROUND             );
        System.out.println(" ╔═══════════════════════════════════════════════════╗  ");
        System.out.println(" ║                                                   ║  ");
        System.out.println(" ║         *** Livraria Filosófica ***               ║  ");                         
        System.out.println(" ║                                                   ║  ");
        System.out.println(" ║      1 - Cadastrar Livro                          ║  ");
        System.out.println(" ║      2 - Listar todos os livros                   ║  ");
        System.out.println(" ║      3 - Consultar ID Livro                       ║  ");
        System.out.println(" ║      4 - Atualizar Dados do Livro                 ║  ");
        System.out.println(" ║      5 - Apagar Livro                             ║  ");
        System.out.println(" ║      0 - Sair                                     ║  ");
        System.out.println(" ║                                                   ║  ");
        System.out.println(" ╚═══════════════════════════════════════════════════╝  ");
        System.out.println("  Entre com a opção desejada:                           ");
        System.out.println("                                                 " + Cores.TEXT_RESET);

        try {
          opcao = leia.nextInt();
          leia.nextLine();
        } catch (InputMismatchException e) {
          opcao = -1;
          System.out.println("\nDigite um número inteiro entre 0 e 5");
          leia.nextLine();
        }

        if (opcao == 0) {
           System.out.println(Cores.TEXT_WHITE_BOLD + "\nLivraria Filosófica 🏛️ - Leio, logo existo!");
           sobre();
           leia.close();
           System.exit(0);
        }

        switch (opcao) {
        case 1: 
          System.out.println(Cores.TEXT_WHITE_BOLD + "Cadastrar Livro \n\n");
                  
          cadastrarProduto();
                  
          keyPress();
          break;
        case 2:
           System.out.println(Cores.TEXT_WHITE_BOLD + "Listar todos os Livros \n\n");
           
           listarProdutos();
           
           keyPress();
           break;
         case 3:
            System.out.println(Cores.TEXT_WHITE_BOLD + "Consultar Livro por ID\n\n");
            
            procurarProdutoPorId();
            
            keyPress();
            break;      
          case 4:
             System.out.println(Cores.TEXT_WHITE_BOLD + "Atualizar dados do Livro \n\n");
             
             atualizarProduto();
             
             keyPress();
             break;
           case 5:
             System.out.println(Cores.TEXT_WHITE_BOLD + "Apagar Livro\n\n");
           
             deletarLivro();
             
             keyPress();
             break;   
           default:
             System.out.println(Cores.TEXT_RED_BOLD + "\nOpção Inválida!\n" + Cores.TEXT_RESET);
             keyPress();
             break;
            }

        }

    }

	public static void sobre() {
		System.out.println("  ╔═══════════════════════════════════════════════════╗  ");
		System.out.println("  ║      Projeto desenvolvido por Milena Svitras      ║  ");
		System.out.println("  ║      Milena Svitras - milenasvitras@gmail.com     ║  ");
		System.out.println("  ║             github.com/misoliv                    ║  ");
		System.out.println("  ╚═══════════════════════════════════════════════════╝  ");
	}
	
    public static void keyPress() {
        System.out.println(Cores.TEXT_RESET + "\nPressione Enter para continuar...");
        leia.nextLine();
    }

    // Produtos de teste
    private static void criarProdutosTeste() {
        produtoController.cadastrar(new LivrosNacionais(produtoController.gerarId(), "A República", 85.50f, 1, 75, "Platão"));
        produtoController.cadastrar(new LivrosImportados(produtoController.gerarId(), "Meditations - Marcus Aurelius", 125.80f, 2, 28, "EUA"));
    }

    private static void listarProdutos() {
        produtoController.listarTodos();
    }

    private static void cadastrarProduto() {
    	
        System.out.print("Digite o nome do Livro: ");
        String nome = leia.nextLine();

        System.out.print("Digite o Tipo (1 - Livros Nacionais | 2 - Livros Importados)");
        int tipo = leia.nextInt();

        System.out.print("Digite o Preço do Livro: ");
        float preco = leia.nextFloat();

        System.out.print("Digite a Quantidade em estoque: ");
        int quantidade = leia.nextInt();
        leia.nextLine(); 

        int id = produtoController.gerarId();

        switch (tipo) {
            case 1 -> { // Livros Nacionais
                System.out.print("Digite o nome do Autor: ");
                String autor = leia.nextLine();
                produtoController.cadastrar(new LivrosNacionais(id, nome, preco, tipo, quantidade, autor));
            }
            case 2 -> { // Livros Importados
                System.out.print("Digite o nome do País: ");
                String pais = leia.nextLine();
                produtoController.cadastrar(new LivrosImportados(id, nome, preco, tipo, quantidade, pais));
            }
            default -> System.out.println(Cores.TEXT_RED_BOLD + "Tipo inválido!" + Cores.TEXT_RESET);
        }
    }

    private static void procurarProdutoPorId() {
    	
        System.out.print("Digite o ID do Livro: ");
        int id = leia.nextInt();
        leia.nextLine();
        
        produtoController.procurarPorId(id);
    }

    private static void deletarLivro() {
    	
        System.out.print("Digite o ID do Livro: ");
        int id = leia.nextInt();
        leia.nextLine();

        Livro produto = produtoController.buscarNaCollection(id);

        if (produto != null) {
        	
            System.out.print("\nTem certeza que deseja excluir este Livro? (S/N): ");
            String confirmacao = leia.nextLine();
            
            if (confirmacao.equalsIgnoreCase("S")) {
                produtoController.deletar(id);
            } else {
                System.out.println("\nOperação cancelada!");
            }
            
        } else {
            System.out.printf("\nO Livro ID %d não foi encontrado!", id);
        }
    }

    private static void atualizarProduto() {
    	
        System.out.print("Digite o ID do Livro: ");
        int id = leia.nextInt();
        leia.nextLine();

        Livro produto = produtoController.buscarNaCollection(id);

        if (produto != null) {
        	
            String nome = produto.getNome();
            int tipo = produto.getTipo();
            float preco = produto.getPreco();
            int quantidade = produto.getQuantidade();

            System.out.printf("Nome atual: %s\nNovo Nome (ENTER para manter): ", nome);
            String entrada = leia.nextLine();
            nome = entrada.isEmpty() ? nome : entrada;

            System.out.printf("Preço atual: %.2f\nNovo Preço (ENTER para manter): ", preco);
            entrada = leia.nextLine();
            preco = entrada.isEmpty() ? preco : Float.parseFloat(entrada);

            System.out.printf("Quantidade atual: %d\nNova Quantidade (ENTER para manter): ", quantidade);
            entrada = leia.nextLine();
            quantidade = entrada.isEmpty() ? quantidade : Integer.parseInt(entrada);

            switch (tipo) {
            case 1 -> { // Livros Nacionais
              String autor = ((LivrosNacionais) produto).getAutor();
              
              System.out.printf("Autor atual: %s\nNovo Autor (ENTER para manter): ", autor);
              entrada = leia.nextLine();
              autor = entrada.isEmpty() ? autor : entrada;
              produtoController.atualizar(new LivrosNacionais(id, nome, preco, tipo, quantidade, autor));
                }
             case 2 -> { // Livros Importados
              String pais = ((LivrosImportados) produto).getPais();
              
               System.out.printf("País atual: %s\nNovo País (ENTER para manter): ", pais);
               entrada = leia.nextLine();
               pais = entrada.isEmpty() ? pais : entrada;
               produtoController.atualizar(new LivrosImportados(id, nome, preco, tipo, quantidade, pais));
                }
                default -> System.out.println(Cores.TEXT_RED_BOLD + "Tipo inválido!" + Cores.TEXT_RESET);
            }

        } else {
            System.out.printf("\nO Livro ID %d não foi encontrado!", id);
        }
    }

}



