// Classe da encomenda normal (também é a classe "pai" da encomenda expressa)
public class EncomendaNormal {
    // Atributos privados (encapsulamento): só podem ser acessados pelos getters e setters
    private int nroPedido;        // número do pedido
    private String dataPostagem;  // data de postagem (guardada como texto, ex: 11/03/2022)
    private float peso;           // peso da encomenda em kg
    private float precoKg;        // preço por kg, vindo do arquivo de configuração

    // Construtor vazio
    public EncomendaNormal() {}

    // Construtor completo: já cria o objeto com todos os dados
    public EncomendaNormal(int nroPedido, String dataPostagem, float peso, float precoKg) {
        this.nroPedido = nroPedido;        // guarda o número do pedido no objeto
        this.dataPostagem = dataPostagem;  // guarda a data de postagem
        this.peso = peso;                  // guarda o peso
        this.precoKg = precoKg;            // guarda o preço por kg
    }

    // Getter: devolve o número do pedido
    public int getNroPedido() {
        return nroPedido;
    }
    // Setter: altera o número do pedido
    public void setNroPedido(int nroPedido) {
        this.nroPedido = nroPedido;
    }
    // Getter: devolve a data de postagem
    public String getDataPostagem() {
        return dataPostagem;
    }
    // Setter: altera a data de postagem
    public void setDataPostagem(String dataPostagem) {
        this.dataPostagem = dataPostagem;
    }
    // Getter: devolve o peso
    public float getPeso() {
        return peso;
    }
    // Setter: altera o peso
    public void setPeso(float peso) {
        this.peso = peso;
    }
    // Getter: devolve o preço por kg
    public float getPrecoKg() {
        return precoKg;
    }
    // Setter: altera o preço por kg
    public void setPrecoKg(float precoKg) {
        this.precoKg = precoKg;
    }

    // Calcula o frete da encomenda normal: peso * preço por kg
    public float calcularFrete() {
        return peso * precoKg;  // devolve o resultado da multiplicação
    }
}
