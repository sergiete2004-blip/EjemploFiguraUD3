package EjemploPelea;

public class Principal {
    static void main() {
        Arma a1 = new Arma("Hacha", 20, 80);
        Personaje guerrero = new Personaje("PiesGuarros", 120, 20, 8, a1);
        Personaje murcielago = new Personaje("Murcielago", 140, 40, 4, null);

        do {
            System.out.println("enemigo ANTES del ataque: " + murcielago);
            System.out.println("personaje :" + guerrero);
            guerrero.Pegar(murcielago);

            if (murcielago.isVivo()){
                murcielago.Pegar(guerrero);
                System.out.println("enemigo DESPUES del ataque: " + murcielago);
            }

        } while(guerrero.isVivo() && murcielago.isVivo());

        System.out.println("-----------------------------------");

        if (!guerrero.isVivo()){
            System.out.println("Has muerto");
        } else {
            System.out.println("Has matado al enemigo");
        }
    }
}
