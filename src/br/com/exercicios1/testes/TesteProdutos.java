package br.com.exercicios1.testes;

import br.com.exercicios1.calculo.Calculavel;
import br.com.exercicios1.model.Livro;
import br.com.exercicios1.model.ProdutoFisico;
import com.sun.management.HotSpotDiagnosticMXBean;

import java.util.Arrays;

public class TesteProdutos {
    public static void main(String[] args) {

        //Instanciação (Polimorfismo Dinâmico em ação)
        // Utililização da Interface como referência. Ela indica que tanto o mue livro
        // Quanto o Produto Físico é calculável
        Calculavel meuLivro = new Livro(50.00,"Java POO Descomplicado");
        Calculavel meuProduto = new ProdutoFisico(100.00, "Teclado Mecênico");

        // 1. Cálculo do Livro (com 15% de desconto)
        // O metodo correto (da classe Livro) é chamado em tempo de execução.
        System.out.println("Preço base do Livro: R$ 50.00");
        System.out.printf("Preço final do Produto: R$ %.2f%n" , meuLivro.calcularPrecoFinal());
        // Resultado esperado: 50.00 - 15% = 42.50

        // 2. Cálculo do Produto Físico (com 8% de taxa)
        // O metodo correto (da classe ProdutoFisico) é chamado em tempo de execução.
        System.out.println("Preço base do meu Produto R$100,00");
        System.out.printf("Preço final do Produto Físico: R$ %.2f%n" , meuProduto.calcularPrecoFinal());
        // Resultado esperado: 100.00 + 8% = 108.00
    }
}