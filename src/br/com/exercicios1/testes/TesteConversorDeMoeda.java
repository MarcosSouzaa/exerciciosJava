package br.com.exercicios1.testes;

import br.com.exercicios1.calculo.ConversaoFinanceira;
import br.com.exercicios1.model.ConversorMoeda;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TesteConversorDeMoeda {
    public static void main(String[] args) {

        ConversorMoeda conversor = new ConversorMoeda();
        conversor.converterDolarParaReal(10);

        ConversaoFinanceira conversor2 = new ConversorMoeda();
        conversor2.converterDolarParaReal(55);
    }
}