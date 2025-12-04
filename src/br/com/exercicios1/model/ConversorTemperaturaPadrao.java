package br.com.exercicios1.model;
/*
Crie uma interface ConversorTemperatura com os métodos celsiusParaFahrenheit() e fahrenheitParaCelsius().
Implemente uma classe ConversorTemperaturaPadrao que implementa essa interface com as fórmulas de conversão
e exibe os resultados.  */

import br.com.exercicios1.calculo.ConversorTemperatura;

public class ConversorTemperaturaPadrao implements ConversorTemperatura {

    @Override
    public void celsiusParaFahrenheit(double celsius) {
        double fahrenheit = celsius * (9.0/5) + 32;
        System.out.println("Conversão de: " + celsius + "°C para Fahrenheit é igual a: " + fahrenheit + "ºF.");
    }

    @Override
    public void fahrenheitParaCelsius(double fahrenheit) {
        double celsius = (fahrenheit - 32) * (5.0 / 9.0);
        System.out.println("Conversão de: " + fahrenheit + "°F para celsius é igual a: " + celsius + "ºC.");
    }
}

