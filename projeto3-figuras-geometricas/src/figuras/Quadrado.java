package figuras;

import interfaces.FiguraGeometrica;

public class Quadrado implements FiguraGeometrica {
    private double lado;

    public Quadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }

    @Override
    public String getTipo() {
        return "Quadrado";
    }

    public double getLado() {
        return lado;
    }
}
