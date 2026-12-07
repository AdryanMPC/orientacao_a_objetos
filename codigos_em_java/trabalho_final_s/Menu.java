import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Menu {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Transportadora transportadora = new Transportadora();

        System.out.println("Digite o nome do arquivo de configuracao: ");
        try {
            transportadora.carregarConfiguracoes(reader.readLine());
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
            return;
        }

        int opcao = -1;
        while (opcao != 0) {
            System.out.println();
            System.out.println("1 - Importar arquivo de encomendas");
            System.out.println("2 - Exibir encomendas Normais");
            System.out.println("3 - Exibir encomendas Expressas");
            System.out.println("0 - Sair");
            opcao = Integer.parseInt(reader.readLine());

            if (opcao == 1) {
                System.out.println("Digite o nome do arquivo de encomendas: ");
                try {
                    transportadora.importarDados(reader.readLine());
                } catch (Exception e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            } else if (opcao == 2) {
                transportadora.exibirNormais();
            } else if (opcao == 3) {
                transportadora.exibirExpressas();
            }
        }
    }
}
