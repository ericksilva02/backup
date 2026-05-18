package service;

import model.Curso;
import model.Usuario;

import java.util.List;

public class RelatorioService {

    public void gerarRelatoriosUsuarios(List<? extends Usuario> usuarios) {
        System.out.println("=== Relatórios de Usuários ===");
        for (Usuario u : usuarios) {
            System.out.println(u.gerarRelatorio());
        }
    }

    public void gerarRelatoriosCursos(List<Curso> cursos) {
        System.out.println("=== Relatórios de Cursos ===");
        for (Curso c : cursos) {
            System.out.println(c.detalharCurso());
        }
    }
}
