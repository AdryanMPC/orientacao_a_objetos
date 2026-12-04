import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStreamReader;

public class Escrita {
    public static void escritaVenda() throws Exception {
        String nomeArqSaida = "preco_venda.csv";
        BufferedWriter arqGravacao = new BufferedWriter(
            new FileWriter(nomeArqSaida));

    String linha = "codigo;produto;preco_venda";
    arqGravacao.write(linha);
    


        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Digite qual margem de lucro deseja: ");
        Float margem = Float.parseFloat(reader.readLine()) / 100;
        //mostrando os campos pedidos no exercicio
        String nomeArqEntrada = "preco_custo.csv";
        BufferedReader arqLeitura = new BufferedReader(
            new FileReader(nomeArqEntrada));
        //le a primeira linha antes de realizar as operacoes matematicas
        arqLeitura.readLine();
        String linhas;
        while ((linhas = arqLeitura.readLine()) != null) {
            String[] vetCampos = linhas.split(";");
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



            arqGravacao.newLine();
            String codigo = "";
            String nomeProduto = "";
            String precoFinau = "";
            linha = codigo + ";" + nomeProduto + ";" + precoFinau;
            arqGravacao.write(linha);
    
        arqGravacao.close();
        }
    }
    public static void escritaArq() throws Exception {
        String nomeArqSaida = "preco_custo.csv";
        BufferedWriter arqGravacao = new BufferedWriter(
            new FileWriter(nomeArqSaida));

    String linha = "codigo;estoque;produto;preco_custo;categoria";
    arqGravacao.write(linha);

    arqGravacao.newLine();
    String codigo = "001";
    String estoque = "45";
    String nomeProduto = "Papel A4";
    String precoCusto = "9,90";
    String categoria = "papelaria";
    linha = codigo + ";" + estoque + ";" + nomeProduto + ";" + precoCusto + ";" + categoria;
    arqGravacao.write(linha);

    arqGravacao.newLine();
    codigo = "002";
    estoque = "666";
    nomeProduto = "Limpa Vidros";
    precoCusto = "4,89";
    categoria = "limpeza";
    linha = codigo + ";" + estoque + ";" + nomeProduto + ";" + precoCusto + ";" + categoria;
    arqGravacao.write(linha);

    arqGravacao.newLine();
    codigo = "003";
    estoque = "3";
    nomeProduto = "Caneta Bic";
    precoCusto = "1,23";
    categoria = "papelaria";
    linha = codigo + ";" + estoque + ";" + nomeProduto + ";" + precoCusto + ";" + categoria;
    arqGravacao.write(linha);

    arqGravacao.newLine();
    codigo = "005";
    estoque = "76";
    nomeProduto = "Envelope A4";
    precoCusto = "0,60";
    categoria = "papelaria";
    linha = codigo + ";" + estoque + ";" + nomeProduto + ";" + precoCusto + ";" + categoria;
    arqGravacao.write(linha);

    arqGravacao.newLine();
    codigo = "008";
    estoque = "1234";
    nomeProduto = "Balde 7l";
    precoCusto = "17,18";
    categoria = "limpeza";
    linha = codigo + ";" + estoque + ";" + nomeProduto + ";" + precoCusto + ";" + categoria;
    arqGravacao.write(linha);

    arqGravacao.newLine();
    codigo = "011";
    estoque = "23";
    nomeProduto = "Cafeteira";
    precoCusto = "152,70";
    categoria = "eletro";
    linha = codigo + ";" + estoque + ";" + nomeProduto + ";" + precoCusto + ";" + categoria;
    arqGravacao.write(linha);

    arqGravacao.newLine();
    codigo = "012";
    estoque = "1";
    nomeProduto = "Televisor 32''";
    precoCusto = "880,00";
    categoria = "eletro";
    linha = codigo + ";" + estoque + ";" + nomeProduto + ";" + precoCusto + ";" + categoria;
    arqGravacao.write(linha);

    arqGravacao.newLine();
    codigo = "013";
    estoque = "7";
    nomeProduto = "Celular xing ling";
    precoCusto = "399,99";
    categoria = "eletro";
    linha = codigo + ";" + estoque + ";" + nomeProduto + ";" + precoCusto + ";" + categoria;
    arqGravacao.write(linha);

    arqGravacao.newLine();
    codigo = "014";
    estoque = "44";
    nomeProduto = "Grill George Foremann";
    precoCusto = "222,76";
    categoria = "eletro";
    linha = codigo + ";" + estoque + ";" + nomeProduto + ";" + precoCusto + ";" + categoria;
    arqGravacao.write(linha);

    arqGravacao.newLine();
    codigo = "004";
    estoque = "6";
    nomeProduto = "Televisor 55''";
    precoCusto = "2102,00";
    categoria = "eletro";
    linha = codigo + ";" + estoque + ";" + nomeProduto + ";" + precoCusto + ";" + categoria;
    arqGravacao.write(linha);
    
    arqGravacao.newLine();
    codigo = "006";
    estoque = "15";
    nomeProduto = "Teclado Bluetooth";
    precoCusto = "197,41";
    categoria = "informática";
    linha = codigo + ";" + estoque + ";" + nomeProduto + ";" + precoCusto + ";" + categoria;
    arqGravacao.write(linha);

    arqGravacao.close();
    }
}
