# Projeto 1 - Sistema de Mensagens de Marketing

Este projeto demonstra o uso de interfaces em Java para implementar um sistema de envio de mensagens de marketing para diferentes canais.

## Estrutura do Projeto

```
projeto1-mensagens-marketing/
├── src/
│   ├── interfaces/
│   │   └── ServicoMensagem.java
│   ├── servicos/
│   │   ├── ServicoSMS.java
│   │   ├── ServicoEmail.java
│   │   ├── ServicoRedesSociais.java
│   │   └── ServicoWhatsApp.java
│   └── AppMensagensMarketing.java
└── README.md
```

## Funcionalidades

- **Interface ServicoMensagem**: Define o contrato que todos os serviços devem implementar
- **Serviços Disponíveis**:
  - SMS
  - E-mail
  - Redes Sociais
  - WhatsApp

## Como Executar

1. Navegue até a pasta do projeto:

   ```
   cd projeto1-mensagens-marketing/src
   ```

2. Compile o projeto:

   ```
   javac *.java interfaces/*.java servicos/*.java
   ```

3. Execute a aplicação:
   ```
   java AppMensagensMarketing
   ```

## Conceitos Demonstrados

- **Interfaces**: Definição de contratos para implementação
- **Polimorfismo**: Tratamento uniforme de diferentes implementações
- **Lambda Expressions**: Uso de forEach para iterar sobre coleções
- **Padrão Strategy**: Diferentes estratégias de envio de mensagens
