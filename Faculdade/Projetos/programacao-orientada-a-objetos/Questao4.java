// Questão 4 – Polimorfismo

class Pessoa {
    protected String nome;

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public String apresentar() {
        return "Olá, eu sou uma pessoa chamada " + nome;
    }
}

class Aluno extends Pessoa {
    private String curso;
    private String matricula;

    public Aluno(String nome, String curso, String matricula) {
        super(nome);
        this.curso = curso;
        this.matricula = matricula;
    }

    @Override
    public String apresentar() {
        return "Olá! Eu sou o aluno " + nome + ", matrícula " + matricula + ", do curso de " + curso + ".";
    }
}

class Professor extends Pessoa {
    private String disciplina;

    public Professor(String nome, String disciplina) {
        super(nome);
        this.disciplina = disciplina;
    }

    @Override
    public String apresentar() {
        return "Olá! Eu sou o professor " + nome + " e leciono a disciplina de " + disciplina + ".";
    }
}

public class Questao4 {
    public static void main(String[] args) {
        Pessoa aluno = new Aluno("Erick da Fonseca Silva", "Análise e Desenvolvimento de Sistemas", "24089087-5");
        Pessoa professor = new Professor("Marcos Almeida", "Programação Orientada a Objetos");

        // Mesmo método, comportamentos diferentes (polimorfismo)
        System.out.println(aluno.apresentar());
        System.out.println(professor.apresentar());
    }
}
