import interfaces.Produto;
import produtos.*;
import java.util.Arrays;
import java.util.List;
import java.text.DecimalFormat;

public class AppCalculoTributos {
    public static void main(String[] args) {
        DecimalFormat df = new DecimalFormat("#.##");

        // Criando produtos de diferentes categorias
        List<Produto> produtos = Arrays.asList(
                new ProdutoAlimentacao("Arroz 5kg", 25.50),
                new ProdutoAlimentacao("Feijão 1kg", 8.90),
                new ProdutoSaudeBemEstar("Vitamina C", 45.00),
                new ProdutoSaudeBemEstar("Proteína Whey", 120.00),
                new ProdutoVestuario("Camiseta", 39.90),
                new ProdutoVestuario("Calça Jeans", 89.90),
                new ProdutoCultura("Livro", 35.00),
                new ProdutoCultura("Ingresso Cinema", 25.00));

        System.out.println("=== SISTEMA DE CÁLCULO DE TRIBUTOS ===\n");

        double totalImpostos = 0;
        double totalPrecos = 0;

        for (Produto produto : produtos) {
            double imposto = produto.calcularImposto();
            totalImpostos += imposto;
            totalPrecos += produto.getPreco();

            System.out.println("Produto: " + produto.getNome());
            System.out.println("Preço: R$ " + df.format(produto.getPreco()));
            System.out.println("Imposto: R$ " + df.format(imposto));
            System.out.println("----------------------------");
        }

        System.out.println("\n=== RESUMO ===");
        System.out.println("Total dos Preços: R$ " + df.format(totalPrecos));
        System.out.println("Total dos Impostos: R$ " + df.format(totalImpostos));
        System.out.println("Percentual médio de imposto: " + df.format((totalImpostos / totalPrecos) * 100) + "%");
    }
}
