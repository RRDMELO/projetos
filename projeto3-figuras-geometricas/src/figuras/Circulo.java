package figuras;

import interfaces.FiguraGeometrica;

public class Circulo implements FiguraGeometrica {
    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }

    @Override
    public String getTipo() {
        return "Círculo";
    }

    public double getRaio() {
        return raio;
    }
}
