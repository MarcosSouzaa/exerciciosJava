package br.com.exercicios1.model;

import br.com.exercicios1.calculo.Calculavel;

/*
Crie uma interface Calculavel com um metodo double calcularPrecoFinal(). Implemente essa interface nas classes
Livro e ProdutoFisico, cada uma retornando o preço final considerando descontos ou taxas adicionais.
*/
public class Livro implements Calculavel {

    private double precoBase;
    private String titulo;


    public Livro(double precoBase, String titulo) {
        this.precoBase = precoBase;
        this.titulo = titulo;
    }

    @Override
    public double calcularPrecoFinal() {
        // Livro tem 15% de desconto
        double desconto = precoBase * 0.15;
        return precoBase - desconto;
    }
    //Metodo para demonstração
    public String getTitulo() {
        return titulo;
    }
}
