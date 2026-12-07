import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Menu {
    public static void main(String[] args) throws Exception {
        // Leitor para o que o usuário digita no teclado
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        // Cria a transportadora (já com os vetores vazios)
        Transportadora transportadora = new Transportadora();

        // Pede o nome do arquivo de configuração ao iniciar o programa
        System.out.println("Digite o nome do arquivo de configuracao: ");
        try {
            // Lê o nome digitado e carrega os preços por kg
            transportadora.carregarConfiguracoes(reader.readLine());
        } catch (Exception e) {
            // Se deu erro (ex: arquivo não existe), mostra a mensagem e encerra o programa
            System.out.println("Erro: " + e.getMessage());
            return;
        }

        // opcao começa em -1 só para entrar no while
        int opcao = -1;
        // Repete o menu até o usuário digitar 0
        while (opcao != 0) {
            // Mostra as opções do menu
            System.out.println();
            System.out.println("1 - Importar arquivo de encomendas");
            System.out.println("2 - Exibir encomendas Normais");
            System.out.println("3 - Exibir encomendas Expressas");
            System.out.println("0 - Sair");
            // Lê a opção digitada e converte para número
            opcao = Integer.parseInt(reader.readLine());

            // Opção 1: importar um arquivo de encomendas
            if (opcao == 1) {
                System.out.println("Digite o nome do arquivo de encomendas: ");
                try {
                    // Lê o nome do arquivo e importa; os dados novos se somam aos que já existem
                    transportadora.importarDados(reader.readLine());
                } catch (Exception e) {
                    // Se deu erro, mostra a mensagem e volta para o menu
                    System.out.println("Erro: " + e.getMessage());
                }
            // Opção 2: listar as normais
            } else if (opcao == 2) {
                transportadora.exibirNormais();
            // Opção 3: listar as expressas
            } else if (opcao == 3) {
                transportadora.exibirExpressas();
            }
        }
    }
}
