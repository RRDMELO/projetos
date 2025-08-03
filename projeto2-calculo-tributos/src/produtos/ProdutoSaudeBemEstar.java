package produtos;

import interfaces.Produto;

public class ProdutoSaudeBemEstar implements Produto {
    private String nome;
    private double preco;

    public ProdutoSaudeBemEstar(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public double calcularImposto() {
        return preco * 0.015; // 1.5%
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
