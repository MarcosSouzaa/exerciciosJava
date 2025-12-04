# 📚 Estudos de Java: Fundamentos e Orientação a Objetos (POO)

## 🌟 Status do Projeto
✅ **Fase 1: Fundamentos e Estruturas de Controle - CONCLUÍDA**
✅ **Fase 2: Implementação de POO (Interfaces e Classes) - EM ANDAMENTO**

## 📝 Descrição

Este repositório documenta minha jornada de aprendizado e consolidação em Java, abrangendo desde os conceitos de lógica e estruturas básicas até a aplicação prática dos pilares da **Programação Orientada a Objetos (POO)**. Os exercícios e implementações visam transformar conhecimento teórico em código funcional e bem estruturado.

---

## 📂 Estrutura do Projeto

O código está organizado em uma estrutura de pacotes (packages) que separa a lógica de negócio dos testes e de outros componentes:

---

## 💡 Conceitos Aplicados

### Fase 1: Fundamentos e Lógica

Esta fase focou na revisão e aplicação de estruturas básicas:

* **Estruturas de Controle:** Uso de `if/else`, `while`, e `switch`.
* **Tipos de Dados:** Manipulação de tipos primitivos (`int`, `double`) e classes (`String`).
* **Conversores:** Implementação de lógica para conversão de temperatura, moeda e tabuada.

### Fase 2: Programação Orientada a Objetos (POO)

Esta é a fase atual, focada na modelagem de sistemas usando os pilares da POO. Exemplo de parte doS Exercícios:

| Conceito | Classes de Exemplo | Descrição |
| :--- | :--- | :--- |
| **Classes e Objetos** | `Livro.java`, `ProdutoFisico.java` | Criação de modelos que representam entidades com atributos e comportamentos. |
| **Interfaces** | `Calculavel.java` | Definição de contratos (métodos obrigatórios) para classes que precisam de funcionalidades comuns. |
| **Implementação** | `Livro`, `ProdutoFisico` | Classes implementam a interface `Calculavel`, fornecendo suas próprias lógicas de preço final (descontos vs. taxas). |
| **Polimorfismo** | `TesteProdutos.java` | Uso de variáveis do tipo `Calculavel` para manipular objetos de tipos diferentes, chamando a implementação correta em tempo de execução. |

---

## 🛠️ Como Executar e Testar

Para executar o código e visualizar os testes:

1.  **Clone o Repositório:**
    ```bash
    git clone [LINK_DO_SEU_REPOSITORIO]
    ```
2.  **Abra no IntelliJ IDEA:**
    * Abra o projeto e garanta que o **JDK 17** esteja configurado como SDK do projeto.
3.  **Execução:**
    * Execute qualquer uma das classes dentro do pacote **`testes`** (ex: `TesteProdutos.java`) para ver a aplicação dos conceitos em ação.
