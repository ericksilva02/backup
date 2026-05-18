// Questão 3 – Herança

// Classe base Pessoa
class Pessoa {
    private String nome;

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}

// Classe derivada Aluno
class Aluno extends Pessoa {
    private String curso;
    private String matricula;

    public Aluno(String nome, String curso, String matricula) {
        super(nome);
        this.curso = curso;
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public String getMatricula() {
        return matricula;
    }
}

// Classe derivada Professor
class Professor extends Pessoa {
    private String disciplina;

    public Professor(String nome, String disciplina) {
        super(nome);
        this.disciplina = disciplina;
    }

    public String getDisciplina() {
        return disciplina;
    }
}

public class Questao3 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("Erick da Fonseca Silva", "Análise e Desenvolvimento de Sistemas", "24089087-5");
        Professor prof = new Professor("Marcos Almeida", "Programação Orientada a Objetos");

        System.out.println("=== Dados do Aluno ===");
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("Matrícula: " + aluno.getMatricula());
        System.out.println("Curso: " + aluno.getCurso());

        System.out.println("\n=== Dados do Professor ===");
        System.out.println("Nome: " + prof.getNome());
        System.out.println("Disciplina: " + prof.getDisciplina());
    }
}
