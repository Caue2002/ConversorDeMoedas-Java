package Trabalho_Uninter;

//Subclasse de Moeda que representa Dólar.
//Acrescenta uma conversão para Real com uma taxa fixa.
public class Dolar extends Moeda {
 // taxa de conversão de 1 USD para R$.
 private static final double TAXA_DOLAR_PARA_REAL = 5.30; 

 public Dolar(double valor) {
     super(valor);
 }

 // Retorna uma informação em forma de texto da moeda.
 @Override
 public String info() {
     return "Dólar: " + valor;
 }

 // Converte o valor em Dólares para Reais utilizando: TAXA_DOLAR_PARA_REAL
 @Override
 public double converterParaReal() {
     return valor * TAXA_DOLAR_PARA_REAL;
 }
}
