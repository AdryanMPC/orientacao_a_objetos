// Herança: EncomendaExpressa "é uma" EncomendaNormal, então já tem
// número do pedido, data, peso e preço por kg, e só acrescenta o que é dela
public class EncomendaExpressa extends EncomendaNormal {
    // Atributos que existem só na encomenda expressa
    private int prazoEntrega;     // prazo de entrega em dias
    private String foneContato;   // telefone de quem recebe

    // Construtor vazio
    public EncomendaExpressa() {}

    // Construtor completo
    public EncomendaExpressa(int nroPedido, String dataPostagem, float peso, float precoKg,
        int prazoEntrega, String foneContato) {

        // super(...) chama o construtor da classe pai e preenche os dados da encomenda normal
        super(nroPedido, dataPostagem, peso, precoKg);
        this.prazoEntrega = prazoEntrega;  // guarda o prazo de entrega
        this.foneContato = foneContato;    // guarda o fone de contato
    }

    // Getter: devolve o prazo de entrega
    public int getPrazoEntrega() {
        return prazoEntrega;
    }
    // Setter: altera o prazo de entrega
    public void setPrazoEntrega(int prazoEntrega) {
        this.prazoEntrega = prazoEntrega;
    }
    // Getter: devolve o fone de contato
    public String getFoneContato() {
        return foneContato;
    }
    // Setter: altera o fone de contato
    public void setFoneContato(String foneContato) {
        this.foneContato = foneContato;
    }

    // Polimorfismo: mesmo nome de método da classe pai, mas com cálculo diferente
    // @Override avisa o Java que estamos reescrevendo um método herdado
    @Override
    public float calcularFrete() {
        // super.calcularFrete() usa o cálculo da classe pai: peso * preço por kg
        float frete = super.calcularFrete();
        // Prazo de até 2 dias: acrescenta 25% (multiplicar por 1.25)
        if (prazoEntrega <= 2) {
            frete = frete * 1.25f;
        }
        // Prazo de 3 dias ou mais: o frete continua só peso * preço por kg
        return frete;
    }
}
