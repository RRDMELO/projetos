import interfaces.FiguraGeometrica;
import figuras.*;
import java.util.Arrays;
import java.util.List;
import java.text.DecimalFormat;

public class AppFigurasGeometricas {
    public static void main(String[] args) {
        DecimalFormat df = new DecimalFormat("#.##");

        // Criando diferentes figuras geométricas
        List<FiguraGeometrica> figuras = Arrays.asList(
                new Quadrado(5.0),
                new Quadrado(8.5),
                new Retangulo(4.0, 7.0),
                new Retangulo(10.0, 3.5),
                new Circulo(3.0),
                new Circulo(6.5));

        System.out.println("=== SISTEMA DE CÁLCULO DE ÁREA DE FIGURAS GEOMÉTRICAS ===\n");

        double areaTotal = 0;

        for (FiguraGeometrica figura : figuras) {
            double area = figura.calcularArea();
            areaTotal += area;

            System.out.println("Figura: " + figura.getTipo());

            // Exibindo detalhes específicos de cada figura
            if (figura instanceof Quadrado) {
                Quadrado quadrado = (Quadrado) figura;
                System.out.println("Lado: " + df.format(quadrado.getLado()) + " unidades");
            } else if (figura instanceof Retangulo) {
                Retangulo retangulo = (Retangulo) figura;
                System.out.println("Base: " + df.format(retangulo.getBase()) + " unidades");
                System.out.println("Altura: " + df.format(retangulo.getAltura()) + " unidades");
            } else if (figura instanceof Circulo) {
                Circulo circulo = (Circulo) figura;
                System.out.println("Raio: " + df.format(circulo.getRaio()) + " unidades");
            }

            System.out.println("Área: " + df.format(area) + " unidades²");
            System.out.println("----------------------------");
        }

        System.out.println("\n=== RESUMO ===");
        System.out.println("Total de figuras calculadas: " + figuras.size());
        System.out.println("Área total: " + df.format(areaTotal) + " unidades²");
        System.out.println("Área média: " + df.format(areaTotal / figuras.size()) + " unidades²");
    }
}
