package EjemplofiguraUD3;

import java.util.Scanner;

public class Principal {
    static void main() {
        Scanner sc = new Scanner(System.in);

        // Figuras
        Figura f = new Figura(3, "rojo");
        Figura f1 = new Figura(4, "verde");
        Figura f2 = new Figura(7, "azul");


        System.out.print("Elige una opción (1, 2 o 3): ");

        // Menú
        switch (sc.nextInt()) {
            case 1:
                System.out.println(f + " " + f.getNumLados() + " lados");
                break;
            case 2:
                System.out.println(f1 + " " + f1.getNumLados() + " lados");
                break;
            default:
                System.out.println(f2);
        }
       /* Scanner sc = new Scanner(System.in);

        // Pedir datos de la figura 1
        System.out.println("Figura 1");
        System.out.print("Número de lados: ");
        int lados1 = sc.nextInt();
        sc.nextLine(); // limpia el salto de línea
        System.out.print("Color: ");
        String color1 = sc.nextLine();

        // Pedir datos de la figura 2
        System.out.println("Figura 2");
        System.out.print("Número de lados: ");
        int lados2 = sc.nextInt();
        sc.nextLine();
        System.out.print("Color: ");
        String color2 = sc.nextLine();

        // Crear los dos objetos
        Figura f1 = new Figura(lados1, color1);
        Figura f2 = new Figura(lados2, color2);

        // Comparar color (la trampa: equals, no ==)
        if (f1.getColor().equalsIgnoreCase(f2.getColor())) {
            System.out.println("Las figuras tienen el mismo color.");
        } else {
            System.out.println("Las figuras tienen distinto color.");
        }

        // Comparar lados (int, sí se usa ==)
        if (f1.getNumLados() == f2.getNumLados()) {
            System.out.println("Las figuras tienen el mismo número de lados.");
        } else {
            System.out.println("Las figuras tienen distinto número de lados.");
        }
        try {
            Figura principal = new Figura(3, "rojo");
            Figura secundaria = null;
            if (principal.getNumLados() > 2) {
                System.out.println("Principal: " + principal.getColor());
            }
            System.out.println("Secundaria: " + secundaria.getColor());
        } catch (Exception e) {
            System.out.println("secundaria no tiene color");
        }*/


       /* f1.setColor("");
        f1.setNumLados(-8);

        System.out.println("DESPUES (COLOR)" + f1.getColor());
        System.out.println("DESPUES (NUMERO):" + f1.getNumLados());
        Punto p = new Punto();*/

        }
    }
