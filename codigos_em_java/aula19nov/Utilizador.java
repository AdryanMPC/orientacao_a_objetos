package aula19nov;

public class Utilizador {
    public static void main(String[] args) {
        System.out.println("[Relógio de pulso]");
        RelogioDePulso rp = new RelogioDePulso();
        System.out.println(rp.getHoras());
        System.out.println(rp.iniciarCronometro());

        System.out.println("");

        System.out.println("[Rádio relógio]");
        RadioRelogio rr = new RadioRelogio();
        System.out.println(rr.ligar());
        System.out.println(rr.trocarEstacao(101.9f));
        System.out.println(rr.desligar());
        System.out.println(rr.getHoras());
    }
}
