package br.com.unicesumar.diagnostico.service;

import br.com.unicesumar.diagnostico.exception.DiagnosticoInvalidoException;
import br.com.unicesumar.diagnostico.model.Doenca;
import br.com.unicesumar.diagnostico.model.Sintoma;

import java.text.Normalizer;
import java.util.List;

public class DiagnosticoBase implements DiagnosticoStrategy {

    @Override
    public Doenca realizarDiagnostico(List<Sintoma> sintomasPaciente, List<Doenca> baseConhecimento) throws DiagnosticoInvalidoException {

        // Validação inicial
        if (sintomasPaciente == null || sintomasPaciente.isEmpty()) {
            throw new DiagnosticoInvalidoException("É necessário informar ao menos um sintoma para o diagnóstico.");
        }

        if (baseConhecimento == null || baseConhecimento.isEmpty()) {
            throw new DiagnosticoInvalidoException("A base de conhecimento do sistema está vazia.");
        }

        // Pega o sintoma que o usuário digitou e já normaliza (tira acentos e põe minúsculo)
        String sintomaBuscado = normalizarTexto(sintomasPaciente.get(0).getNome());

        // Lógica de diagnóstico aprimorada
        for (Doenca doenca : baseConhecimento) {
            for (Sintoma sintomaDoenca : doenca.getSintomas()) {

                // Normaliza o sintoma que está "salvo" no banco falso
                String sintomaDaBase = normalizarTexto(sintomaDoenca.getNome());

                // Usa .contains() em vez de equals.
                // Se a base tem "dor de cabeca" e o usuário digitou "cabeca", ele acha!
                if (sintomaDaBase.contains(sintomaBuscado)) {
                    return doenca;
                }
            }
        }

        // Se o laço terminar e não encontrar nada, lança a exceção
        throw new DiagnosticoInvalidoException("Nenhuma doença correspondente encontrada para o sintoma informado.");
    }

    /**
     * Método auxiliar de Sênior: Remove acentos, cedilhas e deixa tudo em minúsculo
     * para facilitar a comparação das strings.
     */
    private String normalizarTexto(String texto) {
        if (texto == null) return "";

        // Separa os caracteres dos acentos (Ex: 'á' vira 'a' + '´')
        String textoNormalizado = Normalizer.normalize(texto, Normalizer.Form.NFD);

        // Remove os acentos usando Expressão Regular (Regex)
        textoNormalizado = textoNormalizado.replaceAll("[\\p{InCombiningDiacriticalMarks}]", "");

        // Retorna limpo, sem espaços nas pontas e tudo minúsculo
        return textoNormalizado.toLowerCase().trim();
    }
}