package Trabalho_Uninter;    

//Classe principal que contém menu de console e parte de interação com o usuário.

import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Principal {
 public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
     Cofrinho cofrinho = new Cofrinho();
     int opcao = -1;

     // Interface principal da saída de 
     while (opcao != 0) {
         System.out.println("COFRINHO:");
         System.out.println("1-Acrescentar Moeda");
         System.out.println("2-Remover Moeda");
         System.out.println("3-Listar Moedas");
         System.out.println("4-Calcular o total convertido para Real");
         System.out.println("0-Fechar programa");
         System.out.print("Escolha uma opção: ");

         try {
             opcao = scanner.nextInt();
             scanner.nextLine(); // consome quebra de linha

             switch (opcao) {
                 case 1:
                     System.out.println("Escolha o tipo de moeda: 1-Dólar  2-Euro  3-Real");
                     System.out.print("Tipo: ");
                     int tipo = scanner.nextInt();

                     System.out.print("Digite o valor da moeda: ");
                     double valor = scanner.nextDouble();
                     scanner.nextLine();

                     if (valor <= 0) {
                         System.out.println("Valor inválido. O valor deve ser maior que zero.");
                         break;
                     }

                     if (tipo == 1) {
                         cofrinho.adicionar(new Dolar(valor));
                         System.out.println("Dólar acrescentado!.");
                     }		 else if (tipo == 2) {
                    	 		cofrinho.adicionar(new Euro(valor));
                    	 		System.out.println("Euro acrescentado!.");
                     } 				else if (tipo == 3) {
                         				cofrinho.adicionar(new Real(valor));
                         				System.out.println("Real acrescentado!.");
                     }				 		else {
                         					System.out.println("Opção Inexitente.");
                     }
                     break;

                 case 2:
                     if (cofrinho.tamanho() == 0) {
                         System.out.println("Cofrinho vazio. Sem Moedas para remover.");
                     } 	else {
                         System.out.println("Lista de moedas:");
                         List<Moeda> lista = cofrinho.listar();
                         		for (int i = 0; i < lista.size(); i++) {
                         		 System.out.println(i + " - " + lista.get(i).info());
                         }
                         System.out.print("Digite o número de índice da moeda que deseja remover: ");
                         int indice = scanner.nextInt();
                         scanner.nextLine();

                         boolean removido = cofrinho.removerPorIndice(indice);
                         if (removido) {
                             System.out.println("Moeda removida!.");
                         } 		else {
                             	 System.out.println("Número de índice inexistente. Moeda não removida.");
                         }
                     }
                     break;

                 case 3:
                     if (cofrinho.tamanho() == 0) {
                         System.out.println("Cofrinho vazio.");
                     }		 else {
                         	 System.out.println("Moedas no cofrinho:");
                         	 List<Moeda> lista = cofrinho.listar();
                         	 	for (int i = 0; i < lista.size(); i++) {
                         	 		System.out.println(i + " - " + lista.get(i).info());
                         }
                     }
                     break;

                 case 4:
                     double total = cofrinho.totalConvertido();
                     System.out.printf("Total convertido para Real: R$ %.2f%n", total);
                     break;

                 case 0:
                     System.out.println("Encerrando... Até breve!");
                     break;

                 default:
                     System.out.println("Opção inexistente. Tente novamente.");
                     break;
             }

         } catch (InputMismatchException e) {
             System.out.println("Entrada incorreta. Digite um número.");
             scanner.nextLine(); // limpa a opção incorreta.
         }

         System.out.println();
     }

     scanner.close();
 }
}