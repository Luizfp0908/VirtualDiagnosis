# Sistema Especialista de Diagnóstico Virtual 🩺💻

**Desenvolvido pelo Grupo 3:**
* **Camilli Vitória de Lara**
* **Gabriel Palomares**
* **Luiz Francisco Pucci**

Projeto desenvolvido para a disciplina de **Engenharia de Software** da **Unicesumar**. Trata-se de um Sistema Especialista em Java, com interface gráfica em Swing, focado em diagnóstico virtual. O desenvolvimento foi inspirado na arquitetura em camadas e nos conceitos de orientação a objetos apresentados no artigo *"An object-oriented framework for virtual diagnosis"* (Massruhá et al., 2005).

---

## 🦠 Doenças que o Sistema Identifica

O sistema possui uma base de conhecimento inicial (em memória) capaz de cruzar sintomas e identificar as seguintes **20 doenças**:

1. Gripe
2. Dengue
3. COVID-19
4. Enxaqueca
5. Intoxicação Alimentar
6. Rinite Alérgica
7. Asma
8. Anemia
9. Conjuntivite
10. Gastrite
11. Diabetes
12. Hipertensão
13. Sarampo
14. Varicela (Catapora)
15. Hipotireoidismo
16. Apendicite
17. Tuberculose
18. Malária
19. Pneumonia
20. Zika Vírus

*(Dica: Ao testar o sistema, digite sintomas relacionados a essas doenças, como "Febre", "Dor de cabeça", "Falta de ar", "Manchas vermelhas", etc. O sistema ignora acentuação para facilitar a busca!)*

---

## 🚀 Funcionalidades

- **Diagnóstico Inteligente:** Cruzamento de sintomas informados com uma base de conhecimento robusta.
- **Busca Normalizada:** O motor de busca ignora acentuação e diferenças de maiúsculas/minúsculas (ex: "cabeça" e "CABECA" são tratados igualmente).
- **Interface Gráfica (GUI):** Tela limpa e interativa desenvolvida inteiramente com Java Swing, incluindo formatação de campos e botões flat.
- **Auto-correção de Input:** O campo de texto capitaliza automaticamente a primeira letra enquanto o usuário digita.
- **Tratamento de Exceções:** Alertas visuais nativos para erros de regras de negócio ou falhas no sistema.

---

## 🛠️ Tecnologias e Padrões Utilizados

- **Linguagem:** Java (JDK 8 ou superior recomendado).
- **Interface Gráfica:** Java Swing.
- **Arquitetura:** Padrão MVC (Model-View-Controller) com divisão clara em camadas (Apresentação, Negócio e Persistência).
- **Padrões de Projeto:**
  - *Strategy:* Utilizado para definir o contrato de execução do diagnóstico (`DiagnosticoStrategy`).
  - *Injeção de Dependência (Manual):* Baixo acoplamento entre a View e a Service/DAO.
- **Estruturas de Dados:** Uso de Collections (`List` e `Map`) para simulação de um banco de dados em memória e manipulação de entidades.

---

## 📂 Estrutura de Pacotes (Arquitetura)

O código-fonte está organizado seguindo as melhores práticas de Clean Code:

```text
src/
└── br.com.unicesumar.diagnostico/
    ├── dao/          # Interfaces e implementações de persistência (Map/Memória)
    ├── exception/    # Exceções personalizadas (DiagnosticoInvalidoException)
    ├── model/        # Classes de domínio e entidades (Doenca, Sintoma, EntidadeBase)
    ├── service/      # Regras de negócio, normalização de texto e algoritmos (DiagnosticoBase)
    └── view/         # Interface com o usuário construída em Swing (TelaPrincipal)
