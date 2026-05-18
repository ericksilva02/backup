package model;

import java.util.ArrayList;
import java.util.List;

public class Turma {
    private String codigo;
    private Professor professor;
    private Curso curso;
    private List<Aluno> listaAlunos;

    public Turma(String codigo, Professor professor, Curso curso) {
        this.codigo = codigo;
        this.professor = professor;
        this.curso = curso;
        this.listaAlunos = new ArrayList<>();
    }

    public String getCodigo() { return codigo; }
    public Professor getProfessor() { return professor; }
    public Curso getCurso() { return curso; }
    public List<Aluno> getListaAlunos() { return listaAlunos; }

    public boolean adicionarAluno(Aluno a) {
        if (a == null) return false;
        if (!listaAlunos.contains(a)) {
            listaAlunos.add(a);
            return true;
        }
        return false;
    }

    public boolean removerAluno(Aluno a) {
        return listaAlunos.remove(a);
    }

    public String resumoTurma() {
        return "Turma: " + codigo + " | Curso: " + (curso != null ? curso.getNome() : "N/D")
                + " | Professor: " + (professor != null ? professor.getNome() : "N/D")
                + " | Alunos matriculados: " + listaAlunos.size();
    }
}
