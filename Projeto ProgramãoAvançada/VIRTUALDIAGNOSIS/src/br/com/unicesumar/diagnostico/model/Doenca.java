package br.com.unicesumar.diagnostico.model;

import java.util.ArrayList;
import java.util.List;

public class Doenca extends EntidadeBase {
    private String nome;
    private String descricao;
    private List<Sintoma> sintomas; // Uso da coleção List

    public Doenca(int id, String nome, String descricao) {
        super(id);
        this.nome = nome;
        this.descricao = descricao;
        this.sintomas = new ArrayList<>(); // Inicializa a lista vazia
    }

    // Método para adicionar um sintoma à doença
    public void adicionarSintoma(Sintoma sintoma) {
        this.sintomas.add(sintoma);
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public List<Sintoma> getSintomas() {
        return sintomas;
    }
}