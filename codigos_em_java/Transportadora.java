import java.io.BufferedReader;
import java.io.FileReader;

public class Transportadora implements ImportacaoArquivos {
    private EncomendaNormal[] normais = new EncomendaNormal[1000];
    private EncomendaExpressa[] expressas = new EncomendaExpressa[1000];
    private int qtdNormais = 0;
    private int qtdExpressas = 0;
    private float precoNormal;
    private float precoExpressa;

    @Override
    public void carregarConfiguracoes(String arqConfig) throws Exception {
        BufferedReader arqLeitura = new BufferedReader(new FileReader(arqConfig));
        String linha;
        while ((linha = arqLeitura.readLine()) != null) {
            if (linha.trim().isEmpty() || linha.startsWith("Tipo")) {
                continue;
            }
            String[] campos = linha.split(";", -1);
            float preco = Float.parseFloat(campos[2].replace(",", "."));
            if (campos[1].equals("EN")) {
                precoNormal = preco;
            } else if (campos[1].equals("EE")) {
                precoExpressa = preco;
            }
        }
        arqLeitura.close();
    }

    @Override
    public void importarDados(String arqDadosEntrada) throws Exception {
        BufferedReader arqLeitura = new BufferedReader(new FileReader(arqDadosEntrada));
        String linha;
        while ((linha = arqLeitura.readLine()) != null) {
            if (linha.trim().isEmpty() || linha.startsWith("Nro")) {
                continue;
            }
            String[] campos = linha.split(";", -1);
            int nro = Integer.parseInt(campos[0]);
            String data = campos[1];
            float peso = Float.parseFloat(campos[4].replace(",", "."));

            if (campos[2].equals("EN")) {
                if (qtdNormais < normais.length) {
                    normais[qtdNormais] = new EncomendaNormal(nro, data, peso, precoNormal);
                    qtdNormais++;
                } else {
                    System.out.println("Vetor de encomendas normais cheio. Pedido " + nro + " ignorado.");
                }
            } else if (campos[2].equals("EE")) {
                if (qtdExpressas < expressas.length) {
                    int prazo = Integer.parseInt(campos[3]);
                    expressas[qtdExpressas] = new EncomendaExpressa(
                        nro, data, peso, precoExpressa, prazo, campos[5]);
                    qtdExpressas++;
                } else {
                    System.out.println("Vetor de encomendas expressas cheio. Pedido " + nro + " ignorado.");
                }
            }
        }
        arqLeitura.close();
    }

    public void exibirNormais() {
        exibir(normais, qtdNormais);
    }

    public void exibirExpressas() {
        exibir(expressas, qtdExpressas);
    }

    private void exibir(EncomendaNormal[] vetor, int qtd) {
        System.out.println("Nro pedido, Peso, Valor do Frete");
        for (int i = 0; i < qtd; i++) {
            System.out.printf("%d, %.2f, %.2f%n",
                vetor[i].getNroPedido(), vetor[i].getPeso(), vetor[i].calcularFrete());
        }
    }
}
