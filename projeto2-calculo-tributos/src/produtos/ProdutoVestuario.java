package produtos;

import interfaces.Produto;

public class ProdutoVestuario implements Produto {
    private String nome;
    private double preco;

    public ProdutoVestuario(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public double calcularImposto() {
        return preco * 0.025; // 2.5%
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
