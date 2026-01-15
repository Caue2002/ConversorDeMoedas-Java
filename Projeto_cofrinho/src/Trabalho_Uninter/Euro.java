package Trabalho_Uninter;

//Subclasse da Moeda que representa o Euro.
//Acrescenta uma conversão para Real com uma taxa fixa.
public class Euro extends Moeda {
 // Taxa de conversão de 1 EUR para R$
 private static final double TAXA_EURO_PARA_REAL = 5.80; 

 public Euro(double valor) {
     super(valor);
 }

 // Retorna uma informação em forma de texto da moeda.
 @Override
 public String info() {
     return "Euro: " + valor;
 }

 // Converte o valor em Euros para Reais utilizando: TAXA_EURO_PARA_REAL
 @Override
 public double converterParaReal() {
     return valor * TAXA_EURO_PARA_REAL;
 }
}
