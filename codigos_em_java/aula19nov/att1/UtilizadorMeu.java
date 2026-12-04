package aula19nov.att1;

public class UtilizadorMeu {
    public static void main(String[] args) {
        Quadrado q = new Quadrado();
        System.out.println(q.calcularArea());
        
        System.out.println("");

        Retangulo r = new Retangulo();
        System.out.println(r.calcularArea());
        
        System.out.println("");

        Circulo c = new Circulo();
        System.out.println(c.calcularArea());
    }
}
