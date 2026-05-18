// Questão 1 – Classe e Objeto

class Aluno {
    String nome;
    String matricula;
}

public class Questao1 {
    public static void main(String[] args) {
        // Criação do objeto Aluno com os dados de Erick
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Erick da Fonseca Silva";
        aluno1.matricula = "24089087-5";

        // Exibição dos dados
        System.out.println("Nome: " + aluno1.nome);
        System.out.println("Matrícula: " + aluno1.matricula);
    }
}
