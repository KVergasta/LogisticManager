# 📦 Logistic Manager - Sistema de Cálculo de Frete

Como parte do Desafio Dia 06 (100 Dias de Código), este projeto simula um sistema real de gerenciamento logístico. O diferencial técnico reside na aplicação de regras de negócio complexas e variadas para cada categoria de produto, utilizando os pilares da Programação Orientada a Objetos (POO). O sistema oferece uma interface interativa para manipulação de inventário, geração de identificadores únicos e um módulo de persistência desacoplado, permitindo que os dados sobrevivam ao encerramento da aplicação via integração com arquivos CSV.

## 🚀 Funcionalidades

* **Cálculo de Frete Inteligente:**
* **Perecíveis:** Cálculo baseado no peso e nos dias restantes para o vencimento.
* **Volumosos:** Implementação de cálculo de **Peso Cubado** (relação entre volume e peso real) para determinar o frete taxável.
* **Perigosos:** Adição de taxas extras baseadas na **Classe de Risco** (1 a 5) do material.


* **Gestão de Inventário:** Cadastro, listagem e exclusão de itens com geração automática de IDs únicos.
* **Persistência de Dados:** Leitura e escrita em arquivos CSV utilizando a biblioteca OpenCSV.
* **Interface de Console:** Menu interativo para operação completa do sistema pelo usuário.
* **Tratamento de Exceções Customizado:** Validação de entradas do usuário para evitar erros de execução (ex: `WrongAnwserException`).

## 🛠️ Tecnologias Utilizadas

* **Java 8**: Linguagem base do projeto.
* **Lombok**: Utilizado para reduzir o código boilerplate (Getters, Setters e Construtores).
* **OpenCSV**: Biblioteca para manipulação e persistência de dados em arquivos CSV.
* **JUnit**: Cobertura de testes unitários para as fórmulas de cálculo e lógica de serviços.

## 📐 Arquitetura do Projeto

O projeto segue o padrão de **Arquitetura em Camadas**, garantindo a separação de responsabilidades:

1. **Model:** Classes fundamentais e lógica de cálculo de cada tipo de produto.
2. **Service:** Lógica de negócio, orquestração de dados e validações.
3. **View:** Interface de interação com o usuário via terminal.
4. **Repository/Persistence:** Manipulação de arquivos externos para armazenamento duradouro.

## 🧪 Testes Unitários

O sistema conta com uma suíte de testes que valida:

* Fórmulas de frete para produtos volumosos, perigosos e perecíveis.
* Geração de IDs únicos aleatórios.
* Validação de regras de negócio e limites de entrada de dados.

---

### . (Ponto) - Resumo Estratégico para o Estudante

* **Ponto Chave:** Este projeto demonstra sua capacidade de transformar regras de negócio complexas (como o peso cubado da logística real) em código Java limpo e funcional.
* **Aprofundamento:** A separação entre `LogisticaService` e `ManipulaArquivo` permite que, no futuro, você troque o arquivo CSV por um banco de dados real (como PostgreSQL ou MySQL) sem precisar mexer em uma única linha da lógica de cálculo de frete.

