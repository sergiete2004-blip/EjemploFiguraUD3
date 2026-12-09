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
        if (vida <= 0) {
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

    public Arma getArmaPersonaje() {
        return armaPersonaje;
    }

    public void setArmaPersonaje(Arma armaPersonaje) {
        this.armaPersonaje = armaPersonaje;
    }

    public void pegar(Personaje enemigo) {
        int numero = (int) (Math.random() * 10) + 1;
        int damageActual = 0;
        int duraActual = this.armaPersonaje.getDura();

        if (this.armaPersonaje !=null){
             damageActual = (this.getFuerza() + this.armaPersonaje.getDamage());

        }else{
             damageActual = this.getFuerza();
        }


        if (numero <= this.getAgilidad()) {//pego
            damageActual = (this.getFuerza() + this.armaPersonaje.getDamage());
            duraActual --;
            if (!this.armaPersonaje.isRota()) {
                if (!this.armaPersonaje.isRota()) {
                    System.out.println("\tESTA PEGANDO: " + this.getNombre() + "\tImpacto de daño:" + damageActual);

                    int vidaActualEnemigo = enemigo.getVida();
                    int vidaDespuesEnemigo = vidaActualEnemigo - damageActual;
                    enemigo.setVida(vidaDespuesEnemigo);
                }
            }


            //quitar durabilidad
            if (this.armaPersonaje !=null){
                this.armaPersonaje.setDura(duraActual);
            }
            damageActual = this.getFuerza();

        } else {
            System.out.println("\tEsta intentandoi pegar:  " + this.getNombre() + "casi pero no");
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
