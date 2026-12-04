package aula19nov;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class RelogioDePulso implements RelogioInterface {
    
    @Override //sinaliza a implementação do método da interface
    public String getHoras() {
        LocalTime horaAtual = LocalTime.now();
        DateTimeFormatter dtf = 
            DateTimeFormatter.ofPattern("HH:mm:ss");
        return horaAtual.format(dtf);
    }

    public String iniciarCronometro() {
        return "Iniciando o cronômetro . . .";
    }
}
