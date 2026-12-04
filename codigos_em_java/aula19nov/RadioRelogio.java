package aula19nov;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class RadioRelogio implements 
    RadioInterface, RelogioInterface {
    
    @Override
    public String ligar() {
        return "Rádio ligado";
    }
    
    @Override
    public String desligar() {
        return "Rádio desligado";
    }

    @Override
    public String trocarEstacao(float estacao) {
        return "Trocando estação para " + estacao;
    }

    @Override
    public String getHoras() {
        LocalTime horaAtual = LocalTime.now();
        DateTimeFormatter dtf = 
            DateTimeFormatter.ofPattern("HH:mm");
        return horaAtual.format(dtf);
    }
}
