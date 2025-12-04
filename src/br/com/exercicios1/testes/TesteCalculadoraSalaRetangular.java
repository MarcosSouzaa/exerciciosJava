package br.com.exercicios1.testes;

import br.com.exercicios1.model.CalculadoraSalaRetangular;
import com.sun.tools.javac.Main;

public class TesteCalculadoraSalaRetangular {
    public static void main(String[] args) {

        CalculadoraSalaRetangular calculoSala = new CalculadoraSalaRetangular();

        calculoSala.calcularArea(4, 6);
        calculoSala.calcularPerimetro(4, 6);
    }
}
