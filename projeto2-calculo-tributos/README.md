# Projeto 2 - Sistema de Cálculo de Tributos

Este projeto demonstra o uso de interfaces em Java para implementar um sistema de cálculo de impostos para diferentes tipos de produtos.

## Estrutura do Projeto

```
projeto2-calculo-tributos/
├── src/
│   ├── interfaces/
│   │   └── Produto.java
│   ├── produtos/
│   │   ├── ProdutoAlimentacao.java
│   │   ├── ProdutoSaudeBemEstar.java
│   │   ├── ProdutoVestuario.java
│   │   └── ProdutoCultura.java
│   └── AppCalculoTributos.java
└── README.md
```

## Funcionalidades

- **Interface Produto**: Define o contrato para todos os tipos de produtos
- **Tipos de Produtos e Impostos**:
  - Alimentação: 1%
  - Saúde e Bem Estar: 1.5%
  - Vestuário: 2.5%
  - Cultura: 4%

## Como Executar

1. Navegue até a pasta do projeto:

   ```
   cd projeto2-calculo-tributos/src
   ```

2. Compile o projeto:

   ```
   javac *.java interfaces/*.java produtos/*.java
   ```

3. Execute a aplicação:
   ```
   java AppCalculoTributos
   ```

## Conceitos Demonstrados

- **Interfaces**: Definição de contratos para diferentes tipos de produtos
- **Polimorfismo**: Tratamento uniforme de produtos com diferentes regras de imposto
- **Encapsulamento**: Propriedades privadas com métodos de acesso
- **Cálculos Financeiros**: Implementação de diferentes alíquotas de imposto
