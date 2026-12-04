import java.util.Calendar;
import java.util.GregorianCalendar;
import java.text.SimpleDateFormat; // Necessário para a variável 'df'

public class ExemploCalendar {
    public static void main(String[] args) {
        // Inicializa o formatador de data
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");

        // Cria uma data específica
        System.out.println("Criando uma data especifica:");
        GregorianCalendar dtNasc = new GregorianCalendar();
        dtNasc.set(2018, Calendar.FEBRUARY, 27);
        System.out.println("Dt Nascimento: " + df.format(dtNasc.getTime()));

        // Cria uma data a partir de uma String
        System.out.println("\nCriando uma data a partir de uma String:");
        String dataString = "15/07/2025";
        String[] vetDataStrings = dataString.split("/");
        
        dtNasc.set(
            Integer.parseInt(vetDataStrings[2]), // Ano
            Integer.parseInt(vetDataStrings[1]) - 1, // Mês
            Integer.parseInt(vetDataStrings[0])  // Dia
        );
        System.out.println("Nova data: " + df.format(dtNasc.getTime()));
        
    }
}