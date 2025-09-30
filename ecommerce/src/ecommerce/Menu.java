package ecommerce;

import java.util.InputMismatchException;
import java.util.Scanner;

import ecommerce.model.LivrosNacionais;
import ecommerce.model.LivrosImportados;
import ecommerce.util.Cores;

public class Menu {

    private static final Scanner leia = new Scanner(System.in);

    public static void main(String[] args) {

        int opcao;
        
        LivrosNacionais l1 = new LivrosNacionais(1, "A República", 85.50f, 1, 75, "Platão");
        l1.visualizar();		
        		
        LivrosImportados b2 = new LivrosImportados(2, "Meditations - Marcus Aurelius", 125.80f, 2, 28, "EUA");		
        b2.visualizar();
        		
        while (true) {

        System.out.println(Cores.TEXT_CYAN + Cores.ANSI_BLACK_BACKGROUND             );
        System.out.println(" ╔═══════════════════════════════════════════════════╗  ");
        System.out.println(" ║                                                   ║  ");
        System.out.println(" ║         *** Livraria Filosófica ***               ║  ");                         
        System.out.println(" ║                                                   ║  ");
        System.out.println(" ║      1 - Cadastrar Livros                         ║  ");
        System.out.println(" ║      2 - Listar todos os produtos                 ║  ");
        System.out.println(" ║      3 - Consultar ID Produto                     ║  ");
        System.out.println(" ║      4 - Atualizar Dados do Produto               ║  ");
        System.out.println(" ║      5 - Apagar Produto                           ║  ");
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
          System.out.println(Cores.TEXT_WHITE_BOLD + "Cadastrar Produto \n\n");
                  
          
                  
          keyPress();
          break;
        case 2:
           System.out.println(Cores.TEXT_WHITE_BOLD + "Listar todos os Produtos \n\n");
           
           
           
           keyPress();
           break;
         case 3:
            System.out.println(Cores.TEXT_WHITE_BOLD + "Consultar Produto por ID\n\n");
            
            
            
            keyPress();
            break;      
          case 4:
             System.out.println(Cores.TEXT_WHITE_BOLD + "Atualizar dados do Produto \n\n");
             
             
             
             keyPress();
             break;
           case 5:
             System.out.println(Cores.TEXT_WHITE_BOLD + "Apagar Produto\n\n");
           
             
             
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

    
}


