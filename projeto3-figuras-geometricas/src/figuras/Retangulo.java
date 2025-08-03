package figuras;

import interfaces.FiguraGeometrica;

public class Retangulo implements FiguraGeometrica {
    private double base;
    private double altura;

    public Retangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }

    @Override
    public String getTipo() {
        return "Retângulo";
    }

    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }
}
