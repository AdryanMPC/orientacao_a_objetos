public class Menu {
    public static void main(String[] args) {

        // Chama o método que cria o arquivo preco_custo.csv preenchido
        try {
            Escrita.escritaArq(); 
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        try {
            Escrita.escritaVenda(); 
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        /*
        try {
            Leitura.leituraMargem(); 
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        */
        // Chama o método que realiza a leitura do arquivo preco_custo.csv
        /*
        try {
            Leitura.leituraArq(); 
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        */

    }
}
