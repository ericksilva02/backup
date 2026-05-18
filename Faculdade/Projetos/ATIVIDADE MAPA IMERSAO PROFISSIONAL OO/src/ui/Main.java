package ui;

import model.*;
import repository.*;
import service.RelatorioService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static final AlunoRepository alunoRepo = new AlunoRepository();
    private static final ProfessorRepository profRepo = new ProfessorRepository();
    private static final CursoRepository cursoRepo = new CursoRepository();
    private static final TurmaRepository turmaRepo = new TurmaRepository();
    private static final AvaliacaoRepository avaliacaoRepo = new AvaliacaoRepository();
    private static final RelatorioService relService = new RelatorioService();

    public static void main(String[] args) {
        demoInicial();
        menuLoop();
    }

    private static void menuLoop() {
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\n=== SGE - Menu ===");
            System.out.println("1 - Cadastrar Aluno");
            System.out.println("2 - Cadastrar Professor");
            System.out.println("3 - Cadastrar Curso");
            System.out.println("4 - Criar Turma");
            System.out.println("5 - Matricular Aluno em Turma");
            System.out.println("6 - Registrar Avaliação");
            System.out.println("7 - Listar Relatórios (usuários e cursos)");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            String opt = sc.nextLine().trim();
            switch (opt) {
                case "1": cadastrarAluno(sc); break;
                case "2": cadastrarProfessor(sc); break;
                case "3": cadastrarCurso(sc); break;
                case "4": criarTurma(sc); break;
                case "5": matricularAluno(sc); break;
                case "6": registrarAvaliacao(sc); break;
                case "7": gerarRelatorios(); break;
                case "0": running = false; break;
                default: System.out.println("Opção inválida."); break;
            }
        }
        sc.close();
        System.out.println("Encerrando SGE. Até!");
    }

    private static void demoInicial() {
        System.out.println("=== Demo inicial (prints para entregar) ===");

        Curso c1 = new Curso("Engenharia de Software", "ES101", 360);
        CursoPresencial cp = new CursoPresencial("Redes de Computadores", "RD201", 60, "Sala 203");
        CursoEAD ce = new CursoEAD("Programação Web (EAD)", "PW301", 120, "Moodle");
        cursoRepo.salvar(c1);
        cursoRepo.salvar(cp);
        cursoRepo.salvar(ce);

        Aluno a1 = new Aluno("Maria Silva", "maria", "123", "2025001", c1);
        Aluno a2 = new Aluno("João Souza", "joao", "123", "2025002", c1);
        alunoRepo.salvar(a1);
        alunoRepo.salvar(a2);

        Professor p1 = new Professor("Dr. Carlos", "carlos", "123", "Banco de Dados", "PROF001");
        profRepo.salvar(p1);

        Turma t1 = new Turma("TURMA-A", p1, c1);
        turmaRepo.salvar(t1);
        t1.adicionarAluno(a1);
        t1.adicionarAluno(a2);

        Avaliacao av1 = new Avaliacao("Prova 1");
        av1.atribuirNota(8.5);
        RegistroAvaliacao reg1 = new RegistroAvaliacao(a1, t1, av1);
        avaliacaoRepo.salvar(reg1);

        System.out.println("[Fase1] Cursos criados:");
        System.out.println(c1.detalharCurso());
        System.out.println(cp.detalharCurso());
        System.out.println(ce.detalharCurso());

        System.out.println("[Fase1] Alunos criados:");
        System.out.println(a1.gerarRelatorio());
        System.out.println(a2.gerarRelatorio());

        System.out.println("[Fase1] Professor criado:");
        System.out.println(p1.gerarRelatorio());

        System.out.println("[Fase2] Resumo da turma:");
        System.out.println(t1.resumoTurma());

        System.out.println("[Fase3] Registro de avaliação salvo:");
        System.out.println(reg1);

        System.out.println("[Fase5] Teste de autenticação:");
        System.out.println("Aluno maria autentica com senha '123'? " + a1.autenticar("maria", "123"));
        System.out.println("Professor carlos autentica com senha '000'? " + p1.autenticar("carlos", "000"));

        relService.gerarRelatoriosUsuarios(List.of(a1, a2, p1));
        relService.gerarRelatoriosCursos(cursoRepo.listar());
        System.out.println("=== Demo finalizada ===");
    }

    private static void cadastrarAluno(Scanner sc) {
        System.out.print("Nome: "); String nome = sc.nextLine();
        System.out.print("Login: "); String login = sc.nextLine();
        System.out.print("Senha: "); String senha = sc.nextLine();
        System.out.print("Matrícula: "); String matricula = sc.nextLine();
        System.out.print("Código do curso: "); String codigoCurso = sc.nextLine();
        Optional<Curso> oc = cursoRepo.buscarPorCodigo(codigoCurso);
        Curso curso = oc.orElse(null);
        Aluno a = new Aluno(nome, login, senha, matricula, curso);
        alunoRepo.salvar(a);
        System.out.println("Aluno cadastrado: " + a.gerarRelatorio());
    }

    private static void cadastrarProfessor(Scanner sc) {
        System.out.print("Nome: "); String nome = sc.nextLine();
        System.out.print("Login: "); String login = sc.nextLine();
        System.out.print("Senha: "); String senha = sc.nextLine();
        System.out.print("Especialidade: "); String esp = sc.nextLine();
        System.out.print("Registro: "); String reg = sc.nextLine();
        Professor p = new Professor(nome, login, senha, esp, reg);
        profRepo.salvar(p);
        System.out.println("Professor cadastrado: " + p.gerarRelatorio());
    }

    private static void cadastrarCurso(Scanner sc) {
        System.out.print("Tipo (1-Presencial / 2-EAD / 3-Comum): ");
        String tipo = sc.nextLine();
        System.out.print("Nome: "); String nome = sc.nextLine();
        System.out.print("Código: "); String codigo = sc.nextLine();
        System.out.print("Carga horária (h): ");
        int carga;
        try { carga = Integer.parseInt(sc.nextLine()); }
        catch (NumberFormatException e) { System.out.println("Carga inválida. Usando 0."); carga = 0; }

        if (tipo.equals("1")) {
            System.out.print("Sala de aula: "); String sala = sc.nextLine();
            CursoPresencial cp = new CursoPresencial(nome, codigo, carga, sala);
            cursoRepo.salvar(cp);
            System.out.println("Curso presencial cadastrado: " + cp.detalharCurso());
        } else if (tipo.equals("2")) {
            System.out.print("Plataforma: "); String plat = sc.nextLine();
            CursoEAD ce = new CursoEAD(nome, codigo, carga, plat);
            cursoRepo.salvar(ce);
            System.out.println("Curso EAD cadastrado: " + ce.detalharCurso());
        } else {
            Curso c = new Curso(nome, codigo, carga);
            cursoRepo.salvar(c);
            System.out.println("Curso cadastrado: " + c.detalharCurso());
        }
    }

    private static void criarTurma(Scanner sc) {
        System.out.print("Código da turma: "); String codigo = sc.nextLine();
        System.out.print("Registro do professor: "); String reg = sc.nextLine();
        Optional<Professor> op = profRepo.buscarPorRegistro(reg);
        if (op.isEmpty()) { System.out.println("Professor não encontrado."); return; }
        System.out.print("Código do curso: "); String codCurso = sc.nextLine();
        Optional<Curso> oc = cursoRepo.buscarPorCodigo(codCurso);
        if (oc.isEmpty()) { System.out.println("Curso não encontrado."); return; }
        Turma t = new Turma(codigo, op.get(), oc.get());
        turmaRepo.salvar(t);
        System.out.println("Turma criada: " + t.resumoTurma());
    }

    private static void matricularAluno(Scanner sc) {
        System.out.print("Matrícula do aluno: "); String mat = sc.nextLine();
        Optional<Aluno> oa = alunoRepo.buscarPorMatricula(mat);
        if (oa.isEmpty()) { System.out.println("Aluno não encontrado."); return; }
        System.out.print("Código da turma: "); String cod = sc.nextLine();
        Optional<Turma> ot = turmaRepo.buscarPorCodigo(cod);
        if (ot.isEmpty()) { System.out.println("Turma não encontrada."); return; }
        boolean ok = ot.get().adicionarAluno(oa.get());
        System.out.println(ok ? "Aluno matriculado." : "Aluno já estava matriculado.");
    }

    private static void registrarAvaliacao(Scanner sc) {
        System.out.print("Matrícula do aluno: "); String mat = sc.nextLine();
        Optional<Aluno> oa = alunoRepo.buscarPorMatricula(mat);
        if (oa.isEmpty()) { System.out.println("Aluno não encontrado."); return; }
        System.out.print("Código da turma: "); String cod = sc.nextLine();
        Optional<Turma> ot = turmaRepo.buscarPorCodigo(cod);
        if (ot.isEmpty()) { System.out.println("Turma não encontrada."); return; }
        System.out.print("Descrição da avaliação: "); String desc = sc.nextLine();
        Avaliacao av = new Avaliacao(desc);
        System.out.print("Nota (0-10): ");
        double nota;
        try { nota = Double.parseDouble(sc.nextLine()); }
        catch (NumberFormatException e) { System.out.println("Nota inválida."); return; }
        boolean atrib = av.atribuirNota(nota);
        if (!atrib) { System.out.println("Nota inválida. Deve ser entre 0 e 10."); return; }
        RegistroAvaliacao reg = new RegistroAvaliacao(oa.get(), ot.get(), av);
        avaliacaoRepo.salvar(reg);
        System.out.println("Avaliação registrada: " + reg);
    }

    private static void gerarRelatorios() {
        System.out.println("\n--- Relatórios ---");
        relService.gerarRelatoriosUsuarios(alunoRepo.listar());
        relService.gerarRelatoriosUsuarios(profRepo.listar());
        relService.gerarRelatoriosCursos(cursoRepo.listar());
        System.out.println("Registros de avaliações:");
        for (RegistroAvaliacao r : avaliacaoRepo.listar()) {
            System.out.println(r);
        }
        System.out.println("--- Fim relatórios ---");
    }
}
