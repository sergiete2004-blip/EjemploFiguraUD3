package EjemploPelea;

public class Principal {
    static void main() {
        Arma a1 = new Arma("Hacha macabara", 80, 10);
        System.out.println(a1);

        Personaje piesSucios = new Personaje("Pies Sucios", 20, 5, 3, a1);
        System.out.println(piesSucios);
        Personaje enemigo1 = new Personaje("Goblin basico", 20, 3, 1, null);

        do {

        System.out.println("Enemigo ANTES DE PEGARLE DURAMENTE:" + enemigo1);
        piesSucios.pegar(enemigo1);
        System.out.println("enemigo DESPUES:" + enemigo1);

        if (enemigo1.isVivo()){
            System.out.println("Heroe ANTES DE PEGARLE DURAMENTE:" + piesSucios);

            //CONTRATAQUE
            enemigo1.pegar(piesSucios);

            System.out.println("Heroe DEPUES DE PEGARLE DURAMENTE:" + piesSucios);
        }

        }while (piesSucios.isVivo() && enemigo1.isVivo());

        if (piesSucios.isVivo()){
            System.out.println("Gana: " + piesSucios.getNombre());
        }else {
            System.out.println("Gana: " + enemigo1.getNombre());
        }
    }
}
