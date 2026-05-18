package model;

public class CursoPresencial extends Curso {
    private String salaAula;

    public CursoPresencial(String nome, String codigo, int cargaHoraria, String salaAula) {
        super(nome, codigo, cargaHoraria);
        this.salaAula = salaAula;
    }

    public String getSalaAula() { return salaAula; }

    @Override
    public String detalharCurso() {
        return super.detalharCurso() + " | Modalidade: Presencial | Sala: " + salaAula;
    }
}
