package produtos;

import interfaces.Produto;

public class ProdutoCultura implements Produto {
    private String nome;
    private double preco;

    public ProdutoCultura(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public double calcularImposto() {
        return preco * 0.04; // 4%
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
