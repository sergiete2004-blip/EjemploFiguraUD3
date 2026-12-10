package Ejemplodado;

public class Principal {
    public static void main(String[] args) {
        Dado d1 = new Dado();
        Dado d2 = new Dado();

        int veces2 = 0;
        int veces7 = 0;
        int veces12 = 0;

        for (int i = 0; i < 1000; i++){
            int suma = d1.lanzar() + d2.lanzar();

            if(suma == 2){
                veces2++;
            } else if (suma == 7) {
                veces7++;
            } else if (suma == 12) {
                veces12++;
            }

        }
        System.out.println("Suma 2: " + veces2);
        System.out.println("Suma 7: " + veces7);
        System.out.println("Suma 12:" + veces12);
    }
}