package figuras.entities;

import figuras.entities.enums.Color;

/**
 * Classe abstrata: não pode ser instanciada.
 * Possui um método abstrato (area), pois "forma" é genérica demais para saber calcular sua área.
 */
public abstract class Shape {

    private Color color;

    public Shape() {
    }

    public Shape(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public abstract double area();
}
