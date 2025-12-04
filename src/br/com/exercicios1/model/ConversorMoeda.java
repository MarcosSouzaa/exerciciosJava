package br.com.exercicios1.model;

/* Crie uma classe ConversorMoeda que implementa uma interface ConversaoFinanceira com o método
   converterDolarParaReal() para converter um valor em dólar para reais. A classe deve receber o
   valor em dólar como parâmetro.*/

import br.com.exercicios1.calculo.ConversaoFinanceira;

public class ConversorMoeda implements ConversaoFinanceira {

    @Override
    public void converterDolarParaReal(double valorDolar ) {
      double cotacaoDolar = 5.30;
      double valorReal = valorDolar * cotacaoDolar;
        System.out.println( "O valor em reais é: R$ " + valorReal);
    }
}
