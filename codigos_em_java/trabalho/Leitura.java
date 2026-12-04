import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;


public class Leitura {
    BufferedReader reader;
    public static void leituraArq() throws Exception {
        //mostrando todos os campos
        String nomeArqEntrada = "preco_custo.csv";
        BufferedReader arqLeitura = new BufferedReader(
            new FileReader(nomeArqEntrada));
        String linha;
        while ((linha = arqLeitura.readLine()) != null) {
            System.out.println(linha);
        }
        arqLeitura.close();
        
        //mostrando somente um campo
        //arqLeitura = new BufferedReader(
        //new FileReader(nomeArqEntrada));
        //linha = arqLeitura.readLine();
        //while ((linha = arqLeitura.readLine()) != null) {
        //    String[] vetCampos = linha.split(";");
        //    System.out.println("Algo: " + vetCampos[0]);
        //}
        //arqLeitura.close();
    }
    public static void leituraMargem() throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Digite qual margem de lucro deseja: ");
        Float margem = Float.parseFloat(reader.readLine()) / 100;
        //mostrando os campos pedidos no exercicio
        String nomeArqEntrada = "preco_custo.csv";
        BufferedReader arqLeitura = new BufferedReader(
            new FileReader(nomeArqEntrada));
        //le a primeira linha antes de realizar as operacoes matematicas
        arqLeitura.readLine();
        String linha;
        while ((linha = arqLeitura.readLine()) != null) {
            String[] vetCampos = linha.split(";");
            float precoCusto = Float.parseFloat(vetCampos[3].replace(",", "."));
            float valorLucro = precoCusto * margem;
            float precoFinal = precoCusto + valorLucro;
            //primeira versao da impressao "que ja estava funcionando"
            /*System.out.println(
                "Codigo: " + vetCampos[0] + 
                " | Nome: " + vetCampos[2] + 
                " | Preço: " + precoFinal);
            */
            System.out.printf(
                "Codigo: %s | Nome: %s | Preço: R$ %.2f%n",
                vetCampos[0], vetCampos[2], precoFinal);

        }
        arqLeitura.close();
    }
}
