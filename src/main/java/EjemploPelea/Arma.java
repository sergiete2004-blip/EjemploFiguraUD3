package EjemploPelea;

public class Arma {
    private String nombre;
    private int dura = 100;
    private int damage;
    private boolean rota;

    public Arma(String nombre, int damage, int dura) {
        this.setNombre(nombre);
        this.setDamage(damage);
        this.setDura(dura);
        this.setRota(false);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDura() {
        return dura;
    }

    public void setDura(int dura) {
        this.dura = dura;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public boolean isRota() {
        return rota;
    }

    public void setRota(boolean rota) {
        this.rota = rota;
    }

    @Override
    public String toString() {
        return "Arma{" +
                "nombre='" + nombre + '\'' +
                ", dura=" + dura +
                ", damage=" + damage +
                ", rota=" + rota +
                '}';
    }
}