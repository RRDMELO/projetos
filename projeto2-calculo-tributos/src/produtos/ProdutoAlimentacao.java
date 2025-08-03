package produtos;

import interfaces.Produto;

public class ProdutoAlimentacao implements Produto {
    private String nome;
    private double preco;

    public ProdutoAlimentacao(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public double calcularImposto() {
        return preco * 0.01; // 1%
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public double getPreco() {
        return preco;
    }
}
