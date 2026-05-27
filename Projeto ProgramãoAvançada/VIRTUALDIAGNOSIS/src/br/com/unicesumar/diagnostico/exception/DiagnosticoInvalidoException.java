package br.com.unicesumar.diagnostico.exception;

public class DiagnosticoInvalidoException extends Exception {

    // Construtor que recebe a mensagem de erro
    public DiagnosticoInvalidoException(String mensagem) {
        super(mensagem);
    }
}