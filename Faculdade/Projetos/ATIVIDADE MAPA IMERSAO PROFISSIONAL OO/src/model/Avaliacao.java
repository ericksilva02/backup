package model;

public class Avaliacao {
    private double nota;
    private String descricao;

    public Avaliacao(String descricao) {
        this.descricao = descricao;
        this.nota = 0.0;
    }

    public double getNota() { return nota; }
    public String getDescricao() { return descricao; }

    public boolean atribuirNota(double valor) {
        if (valor >= 0.0 && valor <= 10.0) {
            this.nota = valor;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Avaliacao: " + descricao + " | Nota: " + nota;
    }
}
