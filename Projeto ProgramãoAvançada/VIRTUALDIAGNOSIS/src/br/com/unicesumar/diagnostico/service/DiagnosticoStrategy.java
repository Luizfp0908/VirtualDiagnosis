package br.com.unicesumar.diagnostico.service;

import br.com.unicesumar.diagnostico.exception.DiagnosticoInvalidoException;
import br.com.unicesumar.diagnostico.model.Doenca;
import br.com.unicesumar.diagnostico.model.Sintoma;
import java.util.List;

public interface DiagnosticoStrategy {

    // O contrato: recebe os sintomas do paciente e a base de conhecimento,
    // retorna uma Doença e pode lançar nossa exceção customizada.
    Doenca realizarDiagnostico(List<Sintoma> sintomasPaciente, List<Doenca> baseConhecimento) throws DiagnosticoInvalidoException;

}