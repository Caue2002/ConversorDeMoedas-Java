package Trabalho_Uninter;

//Cofrinho.java
//Classe que obtém e armazena as moedas acrescentadas.
//adicionar, remover por número de índice, listar e calcular total convertido.
import java.util.ArrayList;
import java.util.List;

public class Cofrinho {
 // Operação que armazena moedas.
 private List<Moeda> listaMoedas;

 public Cofrinho() {
     listaMoedas = new ArrayList<>();
 }

 // Adiciona uma moeda no cofrinho do usuário.
 public void adicionar(Moeda moeda) {
     listaMoedas.add(moeda);
 }

 // Remove a moeda pelo número de índice: retorna true se removido!.
 public boolean removerPorIndice(int indice) {
     if (indice >= 0 && indice < listaMoedas.size()) {
         listaMoedas.remove(indice);
         	return true;
     } 	else {
    	 	return false;
     }
 }

 // lista todas as moedas do cofrinho, imprimindo a lista atualizada.
 public List<Moeda> listar() {
     	return new ArrayList<>(listaMoedas);
 }

 // calcula o valor total convertido para Real: soma de converterParaReal de cada moeda.
 public double totalConvertido() {
     double soma = 0.0;
     	for (Moeda m : listaMoedas) {
     		soma += m.converterParaReal();
     }
     		return soma;
 }

 // retorna quantidade de moedas (útil para validações)
 public int tamanho() {
	 	return listaMoedas.size();
 }
}
