package br.com.exercicios1.model;

import br.com.exercicios1.calculo.Tabuada;

/* Crie uma classe TabuadaMultiplicacao que implementa uma interface Tabuada com o método mostrarTabuada() para
 exibir a tabuada de um número. A classe deve receber o número como parâmetro.
 */
public class TabuadaMultiplicacao implements Tabuada {

    @Override
    public void mostrarTabuada(int numero) {
        System.out.println("\n---------------------------------------------------------\n");
        System.out.println("Tabuada do Número: " + numero + "\n");

        for(int i = 0; i <= 10; i++){

            int resultado = numero  * i;
            System.out.println( "O número " + numero + " X " + i + " = " + resultado);
        }
        System.out.println("\n---------------------------------------------------------\n");
    }
}
