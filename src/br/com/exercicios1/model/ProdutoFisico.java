package br.com.exercicios1.model;

import br.com.exercicios1.calculo.Calculavel;

public class ProdutoFisico implements Calculavel {

    private  double precoBase;
    private String nome;

    public ProdutoFisico(double precoBase, String nome) {
        this.precoBase = precoBase;
        this.nome = nome;
    }

    @Override
    public double calcularPrecoFinal() {
        // produto físico tem 8% de taxa adicional
        double taxa = precoBase * 0.08;
        return precoBase + taxa;
    }

    public String getNome() {
        return nome;
    }
}

