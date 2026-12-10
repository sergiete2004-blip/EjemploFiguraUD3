package Ejemplomoneda;

public class Moneda {
    private static int creadas = 0;
    private int valor;

    public Moneda() {
        this(1);
        creadas++;
    }

    public Moneda(int valor) {
        this.valor = valor;
        creadas++;
    }

    public static int getCreadas() {
        return creadas;
    }
}
