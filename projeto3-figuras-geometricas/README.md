# Projeto 3 - Sistema de Cálculo de Área de Figuras Geométricas

Este projeto demonstra o uso de interfaces em Java para implementar um sistema de cálculo de área para diferentes figuras geométricas.

## Estrutura do Projeto

```
projeto3-figuras-geometricas/
├── src/
│   ├── interfaces/
│   │   └── FiguraGeometrica.java
│   ├── figuras/
│   │   ├── Quadrado.java
│   │   ├── Retangulo.java
│   │   └── Circulo.java
│   └── AppFigurasGeometricas.java
└── README.md
```

## Funcionalidades

- **Interface FiguraGeometrica**: Define o contrato para todas as figuras geométricas
- **Figuras Disponíveis**:
  - **Quadrado**: possui o valor dos seus lados
  - **Retângulo**: possui os valores de base e altura
  - **Círculo**: possui o atributo raio

## Como Executar

1. Navegue até a pasta do projeto:

   ```
   cd projeto3-figuras-geometricas/src
   ```

2. Compile o projeto:

   ```
   javac *.java interfaces/*.java figuras/*.java
   ```

3. Execute a aplicação:
   ```
   java AppFigurasGeometricas
   ```

## Fórmulas Utilizadas

- **Quadrado**: área = lado²
- **Retângulo**: área = base × altura
- **Círculo**: área = π × raio²

## Conceitos Demonstrados

- **Interfaces**: Definição de contratos para diferentes formas geométricas
- **Polimorfismo**: Tratamento uniforme de figuras com diferentes fórmulas de cálculo
- **Instanceof**: Verificação de tipo para exibição de detalhes específicos
- **Math.PI**: Uso de constantes matemáticas do Java
