package Ejemplomoneda;

public class Principal {
    static void main() {
        Moneda m =new Moneda();
        Moneda m1=new Moneda(2);
        Moneda m2 =new Moneda();
        System.out.println(Moneda.getCreadas());
    }

}
