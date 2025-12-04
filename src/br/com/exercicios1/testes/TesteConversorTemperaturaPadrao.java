package br.com.exercicios1.testes;

import br.com.exercicios1.calculo.ConversorTemperatura;
import br.com.exercicios1.model.ConversorTemperaturaPadrao;

public class TesteConversorTemperaturaPadrao {

    public static void main(String[] args) {

        ConversorTemperaturaPadrao conversor = new ConversorTemperaturaPadrao();

        conversor.celsiusParaFahrenheit(30);
        conversor.fahrenheitParaCelsius(86);

    }
}
