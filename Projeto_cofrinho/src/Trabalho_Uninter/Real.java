package Trabalho_Uninter;

//Subclasse de Moeda que representa Real.
//A conversão do Real para Real retorna o mesmo valor.
public class Real extends Moeda {

 public Real(double valor) {
     super(valor);
 }

 // Retorna uma informação em forma de texto da moeda.
 @Override
 public String info() {
     return "Real: " + valor;
 }

 // Como é Reais, retorna o mesmo valor
 @Override
 public double converterParaReal() {
     return valor;
 }
}
