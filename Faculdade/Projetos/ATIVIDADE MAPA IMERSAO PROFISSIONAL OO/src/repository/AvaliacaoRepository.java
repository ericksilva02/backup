package repository;

import model.RegistroAvaliacao;
import java.util.ArrayList;
import java.util.List;

public class AvaliacaoRepository {
    private final List<RegistroAvaliacao> registros = new ArrayList<>();

    public void salvar(RegistroAvaliacao r) { registros.add(r); }
    public List<RegistroAvaliacao> listar() { return new ArrayList<>(registros); }
}
