package br.com.unicesumar.diagnostico.view;

import br.com.unicesumar.diagnostico.dao.DoencaDAO;
import br.com.unicesumar.diagnostico.dao.DoencaDAOMemoria;
import br.com.unicesumar.diagnostico.exception.DiagnosticoInvalidoException;
import br.com.unicesumar.diagnostico.model.Doenca;
import br.com.unicesumar.diagnostico.model.Sintoma;
import br.com.unicesumar.diagnostico.service.DiagnosticoBase;
import br.com.unicesumar.diagnostico.service.DiagnosticoStrategy;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class TelaPrincipal extends JFrame {

    private DoencaDAO doencaDAO;
    private DiagnosticoStrategy diagnosticoStrategy;

    public TelaPrincipal() {
        // Inicializando as dependências
        doencaDAO = new DoencaDAOMemoria();
        diagnosticoStrategy = new DiagnosticoBase();
        popularBancoFake();

        // 1. Configurações Básicas da Janela
        setTitle("Sistema Especialista Virtual");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false); // Impede de redimensionar e estragar o layout

        // 2. Painel Principal (Simulando a tag <body> do HTML)
        JPanel painelPrincipal = new JPanel();
        painelPrincipal.setLayout(new BoxLayout(painelPrincipal, BoxLayout.Y_AXIS));
        painelPrincipal.setBackground(Color.WHITE);
        // Padding CSS: padding: 30px;
        painelPrincipal.setBorder(new EmptyBorder(30, 30, 30, 30));

        // 3. Estilizando o Título (Simulando uma tag <h1>)
        JLabel lblTitulo = new JLabel("Diagnóstico Médico");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(new Color(44, 62, 80)); // Cor HEX #2C3E50
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 4. Estilizando o Label do Input (Simulando tag <label>)
        JLabel lblSintoma = new JLabel("Qual o sintoma do paciente?");
        lblSintoma.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSintoma.setForeground(new Color(127, 140, 141)); // Cor HEX #7F8C8D
        lblSintoma.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 5. Estilizando o Input (Simulando tag <input type="text">)
        JTextField txtSintoma = new JTextField(20);
        txtSintoma.setMaximumSize(new Dimension(300, 35));
        txtSintoma.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtSintoma.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
                new EmptyBorder(5, 10, 5, 10)
        ));
        txtSintoma.setAlignmentX(Component.CENTER_ALIGNMENT);

        // --- NOVA PARTE: Filtro para deixar a primeira letra maiúscula em tempo real ---
        ((javax.swing.text.AbstractDocument) txtSintoma.getDocument()).setDocumentFilter(new javax.swing.text.DocumentFilter() {
            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, javax.swing.text.AttributeSet attrs) throws javax.swing.text.BadLocationException {
                // Se estiver digitando a primeira letra (offset 0), transforma em maiúscula
                if (offset == 0 && text != null && !text.isEmpty()) {
                    text = text.substring(0, 1).toUpperCase() + text.substring(1);
                }
                super.replace(fb, offset, length, text, attrs);
            }

            @Override
            public void insertString(FilterBypass fb, int offset, String string, javax.swing.text.AttributeSet attr) throws javax.swing.text.BadLocationException {
                if (offset == 0 && string != null && !string.isEmpty()) {
                    string = string.substring(0, 1).toUpperCase() + string.substring(1);
                }
                super.insertString(fb, offset, string, attr);
            }
        });
        // -------------------------------------------------------------------------------

        // 6. Estilizando o Botão (Simulando um botão Bootstrap primário)
        JButton btnDiagnosticar = new JButton("Realizar Diagnóstico");
        btnDiagnosticar.setMaximumSize(new Dimension(300, 40));
        btnDiagnosticar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnDiagnosticar.setBackground(new Color(52, 152, 219)); // Cor HEX #3498DB (Azul)
        btnDiagnosticar.setForeground(Color.WHITE); // Texto branco
        btnDiagnosticar.setFocusPainted(false); // Remove a borda feia ao clicar
        btnDiagnosticar.setBorderPainted(false); // Estilo Flat
        btnDiagnosticar.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Cursor de mãozinha
        btnDiagnosticar.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 7. Ação do Botão
        btnDiagnosticar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String sintomaDigitado = txtSintoma.getText().trim();
                    List<Sintoma> sintomasPaciente = new ArrayList<>();

                    if (!sintomaDigitado.isEmpty()) {
                        sintomasPaciente.add(new Sintoma(999, sintomaDigitado, 1));
                    }

                    Doenca resultado = diagnosticoStrategy.realizarDiagnostico(sintomasPaciente, doencaDAO.listarTodas());

                    // Modificando a cor do painel de alerta para combinar
                    UIManager.put("OptionPane.background", Color.WHITE);
                    UIManager.put("Panel.background", Color.WHITE);

                    JOptionPane.showMessageDialog(TelaPrincipal.this,
                            "Diagnóstico: " + resultado.getNome() + "\n" + resultado.getDescricao(),
                            "Resultado", JOptionPane.INFORMATION_MESSAGE);

                } catch (DiagnosticoInvalidoException ex) {
                    JOptionPane.showMessageDialog(TelaPrincipal.this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(TelaPrincipal.this, "Erro: " + ex.getMessage(), "Erro Crítico", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // 8. Adicionando os componentes ao painel com espaçamentos (Simulando margin-bottom)
        painelPrincipal.add(lblTitulo);
        painelPrincipal.add(Box.createRigidArea(new Dimension(0, 20))); // Margin 20px
        painelPrincipal.add(lblSintoma);
        painelPrincipal.add(Box.createRigidArea(new Dimension(0, 5)));  // Margin 5px
        painelPrincipal.add(txtSintoma);
        painelPrincipal.add(Box.createRigidArea(new Dimension(0, 20))); // Margin 20px
        painelPrincipal.add(btnDiagnosticar);

        // Adiciona o painel principal à janela
        add(painelPrincipal);
    }

    private void popularBancoFake() {
        // 1. Gripe
        Doenca gripe = new Doenca(1, "Gripe", "Infecção viral do sistema respiratório.");
        gripe.adicionarSintoma(new Sintoma(1, "Febre", 2));
        gripe.adicionarSintoma(new Sintoma(2, "Tosse", 1));
        doencaDAO.salvar(gripe);

        // 2. Dengue
        Doenca dengue = new Doenca(2, "Dengue", "Doença viral transmitida por mosquitos.");
        dengue.adicionarSintoma(new Sintoma(3, "Dor nos olhos", 2));
        dengue.adicionarSintoma(new Sintoma(4, "Manchas vermelhas", 3));
        doencaDAO.salvar(dengue);

        // 3. COVID-19
        Doenca covid = new Doenca(3, "COVID-19", "Doença infecciosa causada pelo coronavírus SARS-CoV-2.");
        covid.adicionarSintoma(new Sintoma(5, "Falta de ar", 3));
        covid.adicionarSintoma(new Sintoma(6, "Perda de paladar", 2));
        doencaDAO.salvar(covid);

        // 4. Enxaqueca
        Doenca enxaqueca = new Doenca(4, "Enxaqueca", "Tipo de dor de cabeça intensa e pulsante.");
        enxaqueca.adicionarSintoma(new Sintoma(7, "Dor de cabeca", 3));
        enxaqueca.adicionarSintoma(new Sintoma(8, "Sensibilidade a luz", 2));
        doencaDAO.salvar(enxaqueca);

        // 5. Intoxicação Alimentar
        Doenca intoxicacao = new Doenca(5, "Intoxicação Alimentar", "Doença causada pelo consumo de alimentos contaminados.");
        intoxicacao.adicionarSintoma(new Sintoma(9, "Nausea", 2));
        intoxicacao.adicionarSintoma(new Sintoma(10, "Dor abdominal", 2));
        doencaDAO.salvar(intoxicacao);

        // 6. Rinite Alérgica
        Doenca rinite = new Doenca(6, "Rinite Alérgica", "Inflamação da mucosa nasal causada por alergia.");
        rinite.adicionarSintoma(new Sintoma(11, "Espirros", 1));
        rinite.adicionarSintoma(new Sintoma(12, "Coriza", 1));
        doencaDAO.salvar(rinite);

        // 7. Asma
        Doenca asma = new Doenca(7, "Asma", "Inflamação crônica das vias aéreas.");
        asma.adicionarSintoma(new Sintoma(13, "Chiado no peito", 2));
        asma.adicionarSintoma(new Sintoma(14, "Dificuldade para respirar", 3));
        doencaDAO.salvar(asma);

        // 8. Anemia
        Doenca anemia = new Doenca(8, "Anemia", "Deficiência de glóbulos vermelhos ou hemoglobina.");
        anemia.adicionarSintoma(new Sintoma(15, "Palidez", 1));
        anemia.adicionarSintoma(new Sintoma(16, "Cansaco extremo", 2));
        doencaDAO.salvar(anemia);

        // 9. Conjuntivite
        Doenca conjuntivite = new Doenca(9, "Conjuntivite", "Inflamação da conjuntiva ocular.");
        conjuntivite.adicionarSintoma(new Sintoma(17, "Olhos vermelhos", 2));
        conjuntivite.adicionarSintoma(new Sintoma(18, "Secrecao ocular", 1));
        doencaDAO.salvar(conjuntivite);

        // 10. Gastrite
        Doenca gastrite = new Doenca(10, "Gastrite", "Inflamação do revestimento do estômago.");
        gastrite.adicionarSintoma(new Sintoma(19, "Queimacao no estomago", 2));
        gastrite.adicionarSintoma(new Sintoma(20, "Azia", 1));
        doencaDAO.salvar(gastrite);

        // 11. Diabetes
        Doenca diabetes = new Doenca(11, "Diabetes", "Doença crônica que afeta o metabolismo da glicose.");
        diabetes.adicionarSintoma(new Sintoma(21, "Sede excessiva", 2));
        diabetes.adicionarSintoma(new Sintoma(22, "Vontade frequente de urinar", 1));
        doencaDAO.salvar(diabetes);

        // 12. Hipertensão
        Doenca hipertensao = new Doenca(12, "Hipertensão", "Pressão arterial anormalmente alta.");
        hipertensao.adicionarSintoma(new Sintoma(23, "Dor na nuca", 2));
        hipertensao.adicionarSintoma(new Sintoma(24, "Visao embacada", 2));
        doencaDAO.salvar(hipertensao);

        // 13. Sarampo
        Doenca sarampo = new Doenca(13, "Sarampo", "Infecção viral altamente contagiosa.");
        sarampo.adicionarSintoma(new Sintoma(25, "Erupcoes cutaneas", 3));
        sarampo.adicionarSintoma(new Sintoma(26, "Febre alta", 3));
        doencaDAO.salvar(sarampo);

        // 14. Varicela (Catapora)
        Doenca varicela = new Doenca(14, "Catapora", "Infecção viral que causa bolhas na pele.");
        varicela.adicionarSintoma(new Sintoma(27, "Bolhas na pele", 2));
        varicela.adicionarSintoma(new Sintoma(28, "Coceira intensa", 2));
        doencaDAO.salvar(varicela);

        // 15. Hipotireoidismo
        Doenca hipotireoidismo = new Doenca(15, "Hipotireoidismo", "Produção insuficiente de hormônios pela tireoide.");
        hipotireoidismo.adicionarSintoma(new Sintoma(29, "Ganho de peso inexplicavel", 1));
        hipotireoidismo.adicionarSintoma(new Sintoma(30, "Queda de cabelo", 1));
        doencaDAO.salvar(hipotireoidismo);

        // 16. Apendicite
        Doenca apendicite = new Doenca(16, "Apendicite", "Inflamação do apêndice, exigindo cirurgia.");
        apendicite.adicionarSintoma(new Sintoma(31, "Dor no lado direito do abdome", 3));
        apendicite.adicionarSintoma(new Sintoma(32, "Perda de apetite", 1));
        doencaDAO.salvar(apendicite);

        // 17. Tuberculose
        Doenca tuberculose = new Doenca(17, "Tuberculose", "Doença infecciosa que afeta principalmente os pulmões.");
        tuberculose.adicionarSintoma(new Sintoma(33, "Tosse persistente com sangue", 3));
        tuberculose.adicionarSintoma(new Sintoma(34, "Suor noturno", 2));
        doencaDAO.salvar(tuberculose);

        // 18. Malária
        Doenca malaria = new Doenca(18, "Malária", "Doença infecciosa transmitida por mosquitos infectados.");
        malaria.adicionarSintoma(new Sintoma(35, "Calafrios", 2));
        malaria.adicionarSintoma(new Sintoma(36, "Febre em ciclos", 3));
        doencaDAO.salvar(malaria);

        // 19. Pneumonia
        Doenca pneumonia = new Doenca(19, "Pneumonia", "Infecção que inflama os sacos de ar em um ou ambos os pulmões.");
        pneumonia.adicionarSintoma(new Sintoma(37, "Dor no peito ao respirar", 3));
        pneumonia.adicionarSintoma(new Sintoma(38, "Catarro amarelado", 2));
        doencaDAO.salvar(pneumonia);

        // 20. Zika Vírus
        Doenca zika = new Doenca(20, "Zika Vírus", "Doença viral transmitida pelo mosquito Aedes aegypti.");
        zika.adicionarSintoma(new Sintoma(39, "Erupcoes avermelhadas", 2));
        zika.adicionarSintoma(new Sintoma(40, "Dor nas articulacoes", 2));
        doencaDAO.salvar(zika);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TelaPrincipal().setVisible(true);
        });
    }
}