package br.com.unicesumar.diagnostico.dao;

import br.com.unicesumar.diagnostico.model.Doenca;
import java.util.List;

public interface DoencaDAO {

    // Método para salvar uma doença no "banco"
    void salvar(Doenca doenca);

    // Método para buscar todas as doenças cadastradas
    List<Doenca> listarTodas();

}