// Questão 2 – Encapsulamento

class Aluno {
    // Atributos privados
    private String nome;
    private String matricula;

    // Métodos getters e setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
}

public class Questao2 {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();

        // Define os valores
        aluno1.setNome("Erick da Fonseca Silva");
        aluno1.setMatricula("24089087-5");

        // Exibe os dados originais
        System.out.println("Nome: " + aluno1.getNome());
        System.out.println("Matrícula: " + aluno1.getMatricula());

        // Altera o nome
        aluno1.setNome("Erick F. Silva");

        // Exibe novamente após alteração
        System.out.println("\nApós alteração:");
        System.out.println("Nome: " + aluno1.getNome());
    }
}
