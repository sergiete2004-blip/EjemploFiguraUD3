package EjemplofiguraUD3;

public class Punto {
    private int x;
    private int y;

    public Punto() {
        this(1);
        System.out.println("A");
    }

    public Punto(int x) {
        this(x, x * 2);
        System.out.println("B");
    }

    public Punto(int x, int y) {
        this.x = x;
        this.y = y;
        System.out.println("C: " + x + ", " + y);
    }
}

