package br.com.unicesumar.diagnostico.model;

public class Sintoma extends EntidadeBase {
    private String nome;
    private int gravidade;

    public Sintoma(int id, String nome, int gravidade) {
        super(id); // Chama o construtor da classe pai (EntidadeBase)
        this.nome = nome;
        this.gravidade = gravidade;
    }

    public String getNome() {
        return nome;
    }

    public int getGravidade() {
        return gravidade;
    }
}