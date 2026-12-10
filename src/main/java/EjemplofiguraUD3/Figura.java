package EjemplofiguraUD3;

public class Figura {
    private int numLados;
    private String Color;
    private Punto miPunto;
    private static int numFigura;

    public Figura(){

        this(0, "blanco");
    }

    public int getNumFigura() {
        return numFigura;
    }

    public void setNumFigura(int numFigura) {
        this.numFigura = numFigura;
    }

    public Figura(int numLados) {

        this(numLados, "blanco");
    }

    public Figura(int numLados, String color) {
        this.setNumLados(numLados);
        this.setColor(color);
        numFigura++;
    }

    public int getNumLados() {
        return numLados;

    }

    public void setNumLados(int numLados) {
        if (numLados < 0) {
            this.numLados = 0;
        } else {
            this.numLados = numLados;
        }
    }

    public String getColor() {
        return Color;

    }

    public void setColor(String color) {

        Color = color;
    }

    /*@Override
    public String toString() {
        switch (numLados) {
            case 3:
                return "Triángulo " + Color;
            case 4:
                return "Cuadrilátero " + Color;
            default:
                return "Figura de " + numLados + " lados " + Color;
        }
    }*/

    @Override
    public String toString() {
        String descripcion;
        switch (numLados) {
            case 3:
                descripcion = "Triángulo " + Color;
                break;
            case 4:
                descripcion = "Cuadrilátero " + Color;
                break;
            default:
                descripcion = "Figura de " + numLados + " lados " + Color;
        }
        return descripcion + " [figuras creadas: " + numFigura + "]";
    }

}

