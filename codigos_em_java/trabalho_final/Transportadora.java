import java.io.BufferedReader;
import java.io.FileReader;

// A classe Transportadora implementa a interface, então é obrigada a ter
// os métodos carregarConfiguracoes e importarDados
public class Transportadora implements ImportacaoArquivos {
    // Vetor das encomendas normais, com 1000 posições
    private EncomendaNormal[] normais = new EncomendaNormal[1000];
    // Vetor das encomendas expressas, com 1000 posições
    private EncomendaExpressa[] expressas = new EncomendaExpressa[1000];
    // Quantas posições de cada vetor já estão ocupadas (começam em 0)
    private int qtdNormais = 0;
    private int qtdExpressas = 0;
    // Preços por kg, preenchidos ao ler o arquivo de configuração
    private float precoNormal;
    private float precoExpressa;

    // Arquivo de configuração: Tipo Encomenda;Sigla Tipo;Preco kg
    @Override
    public void carregarConfiguracoes(String arqConfig) throws Exception {
        // Abre o arquivo para leitura
        BufferedReader arqLeitura = new BufferedReader(new FileReader(arqConfig));
        String linha;
        // Lê linha por linha até acabar o arquivo (readLine devolve null no fim)
        while ((linha = arqLeitura.readLine()) != null) {
            // Se a linha é vazia ou é o cabeçalho (começa com "Tipo"), pula para a próxima
            if (linha.trim().isEmpty() || linha.startsWith("Tipo")) {
                continue;
            }
            // Separa a linha nos campos, usando ; como separador
            // O -1 faz o split manter campos vazios no final da linha
            String[] campos = linha.split(";", -1);
            // campos[2] é o preço por kg; troca vírgula por ponto e converte para número
            float preco = Float.parseFloat(campos[2].replace(",", "."));
            // campos[1] é a sigla: EN guarda o preço da normal
            if (campos[1].equals("EN")) {
                precoNormal = preco;
            // EE guarda o preço da expressa
            } else if (campos[1].equals("EE")) {
                precoExpressa = preco;
            }
        }
        // Fecha o arquivo
        arqLeitura.close();
    }

    // Arquivo de dados: Nro pedido;Data postagem;Tipo encomenda;Prazo Entrega;Peso;Fone Contato
    @Override
    public void importarDados(String arqDadosEntrada) throws Exception {
        // Abre o arquivo de encomendas para leitura
        BufferedReader arqLeitura = new BufferedReader(new FileReader(arqDadosEntrada));
        String linha;
        // Lê linha por linha até acabar o arquivo
        while ((linha = arqLeitura.readLine()) != null) {
            // Pula linha vazia e o cabeçalho (começa com "Nro")
            if (linha.trim().isEmpty() || linha.startsWith("Nro")) {
                continue;
            }
            // Separa os campos da linha; o -1 mantém o fone vazio das encomendas normais
            String[] campos = linha.split(";", -1);
            // campos[0] = número do pedido, convertido para int
            int nro = Integer.parseInt(campos[0]);
            // campos[1] = data de postagem (fica como texto)
            String data = campos[1];
            // campos[4] = peso, convertido para float (aceita vírgula ou ponto)
            float peso = Float.parseFloat(campos[4].replace(",", "."));

            // campos[2] = tipo da encomenda. EN = normal
            if (campos[2].equals("EN")) {
                // Só guarda se ainda houver espaço no vetor (limite de 1000)
                if (qtdNormais < normais.length) {
                    // Cria a encomenda na primeira posição livre do vetor
                    normais[qtdNormais] = new EncomendaNormal(nro, data, peso, precoNormal);
                    // Aumenta o contador: a próxima posição livre é a seguinte
                    qtdNormais++;
                } else {
                    System.out.println("Vetor de encomendas normais cheio. Pedido " + nro + " ignorado.");
                }
            // EE = expressa
            } else if (campos[2].equals("EE")) {
                // Só guarda se ainda houver espaço no vetor (limite de 1000)
                if (qtdExpressas < expressas.length) {
                    // campos[3] = prazo de entrega em dias, convertido para int
                    int prazo = Integer.parseInt(campos[3]);
                    // Cria a encomenda expressa; campos[5] é o fone de contato
                    expressas[qtdExpressas] = new EncomendaExpressa(
                        nro, data, peso, precoExpressa, prazo, campos[5]);
                    // Aumenta o contador da expressa
                    qtdExpressas++;
                } else {
                    System.out.println("Vetor de encomendas expressas cheio. Pedido " + nro + " ignorado.");
                }
            }
        }
        // Fecha o arquivo
        arqLeitura.close();
    }

    // Mostra a lista das encomendas normais
    public void exibirNormais() {
        exibir(normais, qtdNormais);
    }

    // Mostra a lista das encomendas expressas
    public void exibirExpressas() {
        exibir(expressas, qtdExpressas);
    }

    // Um único método serve para os dois vetores, porque EncomendaExpressa
    // também é uma EncomendaNormal (herança)
    // Polimorfismo: em cada objeto, calcularFrete() usa o cálculo do seu próprio tipo
    private void exibir(EncomendaNormal[] vetor, int qtd) {
        // Cabeçalho da lista
        System.out.println("Nro pedido, Peso, Valor do Frete");
        // Percorre só as posições ocupadas (0 até qtd - 1)
        for (int i = 0; i < qtd; i++) {
            // Mostra um item por linha; %.2f = número com 2 casas decimais, %n = quebra de linha
            System.out.printf("%d, %.2f, %.2f%n",
                vetor[i].getNroPedido(), vetor[i].getPeso(), vetor[i].calcularFrete());
        }
    }
}
