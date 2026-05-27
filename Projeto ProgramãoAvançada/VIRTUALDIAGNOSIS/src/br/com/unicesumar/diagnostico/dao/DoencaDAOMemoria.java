package br.com.unicesumar.diagnostico.dao;

import br.com.unicesumar.diagnostico.model.Doenca;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DoencaDAOMemoria implements DoencaDAO {

    // Uso da coleção Map para simular a tabela do banco de dados
    // A chave (Integer) será o ID da doença, e o valor (Doenca) será o objeto completo
    private Map<Integer, Doenca> bancoDeDados = new HashMap<>();

    @Override
    public void salvar(Doenca doenca) {
        bancoDeDados.put(doenca.getId(), doenca);
    }

    @Override
    public List<Doenca> listarTodas() {
        // Converte os valores do Map para uma List antes de retornar
        return new ArrayList<>(bancoDeDados.values());
    }
}