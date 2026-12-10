package Ejemplodado;

import java.util.Random;

public class Dado {
    private static final Random GENERADOR = new Random();
    private int caras;
    private int valor;

    public Dado() {
        this(6);
    }

    public Dado(int caras) {
        this.caras = caras;
        this.valor = 1;
    }

    public int lanzar() {
        valor = GENERADOR.nextInt(1, caras + 1);
        return valor;
    }

    public int getValor() {
        return valor;
    }
}
