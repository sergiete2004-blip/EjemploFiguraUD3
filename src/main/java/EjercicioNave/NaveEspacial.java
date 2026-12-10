package EjercicioNave;

public class NaveEspacial {
    private String nombre;
    private Double combustible;
    private Boolean enMision = true;

    public NaveEspacial(String nombre, Double combustible, Boolean enMision) {
        this.nombre = nombre;
        this.combustible = combustible;
        this.enMision = enMision;
    }

    public Double getCombustible() {
        return combustible;
    }

    public void setCombustible(Double combustible) {
        this.combustible = combustible;
    }


}
