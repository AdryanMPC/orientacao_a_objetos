import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LeitorCSV {
    public static void main(String[] args) {
        String arquivo = "dados.csv";
        String linha;
        int linhaAlvo = 2; // Exemplo: quer a linha 2 (começando do 0 ou 1)
        int colunaAlvo = 1; // Exemplo: quer o 2º campo (índice 1)
        int linhaAtual = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            while ((linha = br.readLine()) != null) {
                if (linhaAtual == linhaAlvo) {
                    // Divide a linha usando a vírgula como delimitador
                    String[] campos = linha.split(",");
                    
                    // Acessa o campo pelo índice da coluna
                    if (colunaAlvo < campos.length) {
                        String valorEspecifico = campos[colunaAlvo];
                        System.out.println("Valor encontrado: " + valorEspecifico);
                    }
                    break;
                }
                linhaAtual++;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
