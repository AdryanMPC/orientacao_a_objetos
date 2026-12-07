public class EncomendaNormal {
    private int nroPedido;
    private String dataPostagem;
    private float peso;
    private float precoKg;

    public EncomendaNormal() {}

    public EncomendaNormal(int nroPedido, String dataPostagem, float peso, float precoKg) {
        this.nroPedido = nroPedido;
        this.dataPostagem = dataPostagem;
        this.peso = peso;
        this.precoKg = precoKg;
    }

    public int getNroPedido() {
        return nroPedido;
    }
    public void setNroPedido(int nroPedido) {
        this.nroPedido = nroPedido;
    }
    public String getDataPostagem() {
        return dataPostagem;
    }
    public void setDataPostagem(String dataPostagem) {
        this.dataPostagem = dataPostagem;
    }
    public float getPeso() {
        return peso;
    }
    public void setPeso(float peso) {
        this.peso = peso;
    }
    public float getPrecoKg() {
        return precoKg;
    }
    public void setPrecoKg(float precoKg) {
        this.precoKg = precoKg;
    }

    public float calcularFrete() {
        return peso * precoKg;
    }
}
