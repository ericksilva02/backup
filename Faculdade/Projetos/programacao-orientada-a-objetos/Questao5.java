// Questão 5 – Interface

// Interface Avaliado
interface Avaliado {
    String avaliarDesempenho();
}

class Pessoa {
    protected String nome;

    public Pessoa(String nome) {
        this.nome = nome;
    }
}

class Aluno extends Pessoa implements Avaliado {
    private String curso;
    private String matricula;

    public Aluno(String nome, String curso, String matricula) {
        super(nome);
        this.curso = curso;
        this.matricula = matricula;
    }

    @Override
    public String avaliarDesempenho() {
        return "Aluno " + nome + " (RA: " + matricula + ") obteve ótimo desempenho no curso de " + curso + "!";
    }
}

public class Questao5 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("Erick da Fonseca Silva", "Análise e Desenvolvimento de Sistemas", "24089087-5");
        System.out.println(aluno.avaliarDesempenho());
    }
}
