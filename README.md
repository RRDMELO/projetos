# Projetos Java - Domínio, Interfaces e Lambda

Este workspace contém 3 projetos Java que demonstram o uso de interfaces, polimorfismo e expressões lambda.

## Estrutura do Workspace

```
projetos/
├── projeto1-mensagens-marketing/     # Sistema de envio de mensagens
├── projeto2-calculo-tributos/        # Sistema de cálculo de impostos
├── projeto3-figuras-geometricas/     # Sistema de cálculo de área
├── src/                              # Projeto original (Hello World)
├── lib/                              # Dependências
└── README.md                         # Este arquivo
```

## Projetos Disponíveis

### 1. Sistema de Mensagens de Marketing

- **Localização**: `projeto1-mensagens-marketing/`
- **Objetivo**: Demonstrar como enviar a mesma mensagem para diferentes serviços
- **Serviços**: SMS, E-mail, Redes Sociais, WhatsApp
- **Conceitos**: Interfaces, Polimorfismo, Lambda Expressions

### 2. Sistema de Cálculo de Tributos

- **Localização**: `projeto2-calculo-tributos/`
- **Objetivo**: Calcular impostos para diferentes tipos de produtos
- **Tipos**: Alimentação (1%), Saúde (1.5%), Vestuário (2.5%), Cultura (4%)
- **Conceitos**: Interfaces, Encapsulamento, Cálculos Financeiros

### 3. Sistema de Figuras Geométricas

- **Localização**: `projeto3-figuras-geometricas/`
- **Objetivo**: Calcular área de diferentes figuras geométricas
- **Figuras**: Quadrado, Retângulo, Círculo
- **Conceitos**: Interfaces, Polimorfismo, Fórmulas Matemáticas

## Como Executar os Projetos

Cada projeto possui seu próprio README com instruções específicas. Para executar qualquer projeto:

1. Navegue até a pasta do projeto desejado
2. Entre na pasta `src`
3. Compile com: `javac *.java interfaces/*.java [pasta-especifica]/*.java`
4. Execute com: `java App[NomeDoProjeto]`

**Nota**: Os arquivos `.class` compilados são automaticamente ignorados pelo Git através do arquivo `.gitignore`.

## Conceitos Demonstrados

- **Interfaces**: Contratos que definem métodos que as classes devem implementar
- **Polimorfismo**: Capacidade de tratar objetos diferentes de forma uniforme
- **Encapsulamento**: Proteção de dados através de modificadores de acesso
- **Lambda Expressions**: Expressões funcionais para código mais conciso
- **Padrão Strategy**: Diferentes algoritmos/estratégias para o mesmo problema
