package model;

public class Aluno extends Usuario {
    private String matricula;
    private Curso curso;

    public Aluno(String nome, String login, String senha, String matricula, Curso curso) {
        super(nome, login, senha);
        this.matricula = matricula;
        this.curso = curso;
    }

    public String getMatricula() { return matricula; }
    public Curso getCurso() { return curso; }

    @Override
    public String gerarRelatorio() {
        return "Aluno: " + nome + " | Matrícula: " + matricula + " | Curso: " + (curso != null ? curso.getNome() : "N/D");
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }
}
