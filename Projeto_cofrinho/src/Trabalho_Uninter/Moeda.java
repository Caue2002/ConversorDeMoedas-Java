package Trabalho_Uninter;

//Retrata o valor armazenado e roda métodos abstratos para conversão e info.
public abstract class Moeda {
 // valor da moeda.
 protected double valor;

 // construtor que inícia o valor
 public Moeda(double valor) {
     this.valor = valor;
 }

 // Retorna uma mensagem com informações da moeda, ex: "Real: 5.0".
 public abstract String info();

 // Converte o valor da moeda para Real (R$) e retorna o valor convertido para o usuário.
 public abstract double converterParaReal();

 // Get do valor
 public double getValor() {
     return valor;
 }
}

