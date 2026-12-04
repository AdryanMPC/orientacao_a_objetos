public class Turma {
    private int nroTurma;
    private String nomeCurso;
    private int anoIngresso;
    private int qtdAlunos;
    private Aluno[] vetAlunos;

    public Turma() {
        this.vetAlunos = new Aluno[2];
    }
    public int getNroTurma() {
        return nroTurma;
    }
    public void setNroTurma(int nroTurma) {
        this.nroTurma = nroTurma;
    }
    public int getAnoIngresso() {
        return anoIngresso;
    }
    public void setAnoIngresso(int anoIngresso) {
        this.anoIngresso = anoIngresso;
    }
    public int getQtdAlunos() {
        return qtdAlunos;
    }
    public String getNomeCurso() {
        return nomeCurso;
    }
    public void setNomeCurso(String nomeCurso) {
        this.nomeCurso = nomeCurso;
    }
    public Aluno getAluno(int pos) {
        return this.vetAlunos[pos];
    }
    public void setAluno(Aluno a) {
        if (this.qtdAlunos < 2) {
            this.vetAlunos[qtdAlunos] = a;
            qtdAlunos++;
        }
    }
}
