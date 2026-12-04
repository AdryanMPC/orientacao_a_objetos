public class Escola {
    private String nome;
    private String fone;
    private int qtdTurmas;
    private Turma[] vetTurmas;

    public Escola() {
        this.vetTurmas = new Turma[2];
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getFone() {
        return fone;
    }
    public void setFone(String fone) {
        this.fone = fone;
    }
    public int getQtdTurmas() {
        return qtdTurmas;
    }
    public void setQtdTurmas(int qtdTurmas) {
        this.qtdTurmas = qtdTurmas;
    }
    public Turma getTurma(int pos) {
        return this.vetTurmas[pos];
    }
    public void setTurma(Turma t) {
        if (this.qtdTurmas < 2) {
            this.vetTurmas[qtdTurmas] = t;
            qtdTurmas++;
        }
    }
}
