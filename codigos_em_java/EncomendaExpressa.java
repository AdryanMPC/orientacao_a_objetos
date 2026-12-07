public class EncomendaExpressa extends EncomendaNormal {
    private int prazoEntrega;
    private String foneContato;

    public EncomendaExpressa() {}

    public EncomendaExpressa(int nroPedido, String dataPostagem, float peso, float precoKg,
        int prazoEntrega, String foneContato) {

        super(nroPedido, dataPostagem, peso, precoKg);
        this.prazoEntrega = prazoEntrega;
        this.foneContato = foneContato;
    }

    public int getPrazoEntrega() {
        return prazoEntrega;
    }
    public void setPrazoEntrega(int prazoEntrega) {
        this.prazoEntrega = prazoEntrega;
    }
    public String getFoneContato() {
        return foneContato;
    }
    public void setFoneContato(String foneContato) {
        this.foneContato = foneContato;
    }

    @Override
    public float calcularFrete() {
        float frete = super.calcularFrete();
        if (prazoEntrega <= 2) {
            frete = frete * 1.25f;
        }
        return frete;
    }
}
