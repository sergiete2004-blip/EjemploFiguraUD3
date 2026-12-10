package EjemploPelea;

public class Personaje {
    private String nombre;
    private int vida;
    private int fuerza;
    private int agilidad;
    private Arma armaPersonaje;
    private boolean vivo = true;

    public Personaje(String nombre, int vida, int fuerza, int agilidad, Arma armaPersonaje) {
        this.setNombre(nombre);
        this.setVida(vida);
        this.setFuerza(fuerza);
        this.setAgilidad(agilidad);
        this.setArmaPersonaje(armaPersonaje);
    }

    public Personaje(String nombre, int vida, int fuerza, int agilidad) {
        this.setNombre(nombre);
        this.setVida(vida);
        this.setFuerza(fuerza);
        this.setAgilidad(agilidad);
    }

    public Arma getArmaPersonaje() {
        return armaPersonaje;
    }

    public void setArmaPersonaje(Arma armaPersonaje) {
        this.armaPersonaje = armaPersonaje;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        if (vida <= 0){
            this.vida = 0;
            this.setVivo(false);
        } else {
            this.vida = vida;
        }
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    public int getAgilidad() {
        return agilidad;
    }

    public void setAgilidad(int agilidad) {
        this.agilidad = agilidad;
    }

    public boolean isVivo() {
        return vivo;
    }

    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }

    // Métodos de acción a partir de aquí

    public void Pegar(Personaje objetivo){
        int numero = (int) (Math.random()*10)+1;
        System.out.println("\t Está pegando: " + this.getNombre());
        int damageActual = 0;
        int duraActual = 0;

        if( numero <= this.getAgilidad()) { //Si pego
            if(this.armaPersonaje != null && !this.armaPersonaje.isRota()){
                duraActual = this.armaPersonaje.getDura();
                damageActual = (this.getFuerza() + this.armaPersonaje.getDamage());
                System.out.println("\tEstá pegando: " + this.getNombre() + " \timpacto de: " + damageActual);

                //quitar durabilidad;
                duraActual -= 10;
                this.armaPersonaje.setDura(duraActual);
            } else {
                damageActual = this.getFuerza();
            }

            int vidaAntesObjetivo = objetivo.getVida();
            int vidaDespuesObjetivo = vidaAntesObjetivo - damageActual;
            objetivo.setVida(vidaDespuesObjetivo);

        } else { //Si fallo
            System.out.println("Has fallado");
        }
    }

    @Override
    public String toString() {
        return "Personaje{" +
                "nombre='" + nombre + '\'' +
                ", vida=" + vida +
                ", fuerza=" + fuerza +
                ", agilidad=" + agilidad +
                ", armaPersonaje=" + armaPersonaje +
                '}';
    }
}
