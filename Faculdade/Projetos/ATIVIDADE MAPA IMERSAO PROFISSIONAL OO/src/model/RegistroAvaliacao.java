package model;

public class RegistroAvaliacao {
    private Aluno aluno;
    private Turma turma;
    private Avaliacao avaliacao;

    public RegistroAvaliacao(Aluno aluno, Turma turma, Avaliacao avaliacao) {
        this.aluno = aluno;
        this.turma = turma;
        this.avaliacao = avaliacao;
    }

    public Aluno getAluno() { return aluno; }
    public Turma getTurma() { return turma; }
    public Avaliacao getAvaliacao() { return avaliacao; }

    @Override
    public String toString() {
        String turmaCod = turma != null ? turma.getCodigo() : "N/D";
        return "Registro -> Aluno: " + aluno.getNome() + " | Turma: " + turmaCod + " | " + avaliacao.toString();
    }
}
