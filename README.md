# EasyFrete

Sistema de gerenciamento de entregas desenvolvido em Java, com o objetivo de demonstrar a aplicação de seis padrões de projeto: **Builder, Factory Method, Strategy, Adapter, Proxy e Observer**.

O sistema funciona por meio de uma interface de console e permite cadastrar entregas, calcular fretes, acompanhar alterações de status e consultar o histórico de notificações.

## Funcionalidades

- Cadastro de clientes e entregas.
- Registro de endereços de origem e destino.
- Seleção de modalidades de entrega.
- Cálculo de frete conforme a modalidade escolhida.
- Listagem de entregas cadastradas.
- Busca de entregas por identificador (UUID).
- Atualização do status das entregas.
- Ativação e desativação de notificações.
- Registro e consulta do histórico de alterações.

### Modalidades de entrega

| Modalidade | Descrição |
|---|---|
| Econômica | Cálculo com tarifa reduzida. |
| Expressa | Cálculo com tarifa diferenciada para entregas expressas. |
| Agendada | Cálculo com tarifa específica para entregas agendadas. |
| Terceirizada | Utiliza um serviço externo simulado para calcular o frete. |

## Padrões de projeto utilizados

### 1. Builder

Utilizado na classe `Entrega`, por meio de uma classe interna `Builder`.

Permite construir objetos `Entrega` utilizando chamadas encadeadas, organizando a atribuição dos atributos antes da criação do objeto.

### 2. Factory Method

Utilizado para encapsular a criação das diferentes implementações de cálculo de frete.

A classe abstrata `CriadorCalculoFrete` define o método de criação, enquanto os criadores concretos são responsáveis por instanciar cada modalidade.

### 3. Strategy

Utilizado para encapsular os diferentes algoritmos de cálculo de frete.

A interface `CalculoFrete` define o contrato comum, implementado pelas classes:

- `FreteEconomico`
- `FreteExpresso`
- `FreteAgendado`
- `FreteTerceirizadoAdapter`

Dessa forma, o sistema pode utilizar diferentes algoritmos sem precisar concentrar todas as fórmulas em uma única classe.

### 4. Adapter

Utilizado na classe `FreteTerceirizadoAdapter`.

Adapta a interface do serviço externo `ServicoExternoFrete` à interface `CalculoFrete`, permitindo que o serviço terceirizado seja utilizado pelo restante do sistema sem alterar seu contrato.

### 5. Proxy

Utilizado na classe `CalculoFreteProxy`.

Atua como intermediário entre o serviço de cálculo e a estratégia real, realizando verificações antes de permitir a execução do cálculo.

Entre as verificações estão a existência da entrega, a validade do peso e a presença dos endereços de origem e destino.

### 6. Observer

Utilizado para notificar diferentes observadores quando o status de uma entrega é atualizado.

O serviço `ServicoEntrega` mantém os observadores registrados e os notifica após uma alteração.

O projeto possui duas implementações:

- `EntregaConsoleObserver`: exibe uma notificação no console.
- `EntregaHistoricoObserver`: registra as alterações em um histórico consultável durante a execução.

## Estrutura do projeto

```text
src/
└── com/
    └── easyfrete/
        ├── Main.java
        ├── console/
        │   └── EasyFreteConsole.java
        ├── entrega/
        │   ├── Cliente.java
        │   ├── Endereco.java
        │   ├── Entrega.java
        │   ├── ServicoEntrega.java
        │   ├── StatusEntrega.java
        │   └── TipoEntrega.java
        ├── frete/
        │   ├── CalculoFrete.java
        │   ├── CalculoFreteProxy.java
        │   ├── CriadorCalculoFrete.java
        │   ├── CriadorFreteAgendado.java
        │   ├── CriadorFreteEconomico.java
        │   ├── CriadorFreteExpresso.java
        │   ├── CriadorFreteTerceirizado.java
        │   ├── FreteAgendado.java
        │   ├── FreteEconomico.java
        │   ├── FreteExpresso.java
        │   └── ServicoCalculoFrete.java
        ├── integracao/
        │   ├── FreteTerceirizadoAdapter.java
        │   └── ServicoExternoFrete.java
        └── notificacao/
            ├── EntregaConsoleObserver.java
            ├── EntregaHistoricoObserver.java
            └── EntregaObserver.java
```

## Fluxo de cálculo do frete

1. O usuário seleciona uma entrega cadastrada.
2. O sistema identifica a modalidade de entrega.
3. O Factory Method seleciona o criador correspondente.
4. O criador instancia a implementação de cálculo adequada.
5. O Proxy realiza as verificações necessárias.
6. A estratégia executa o cálculo do frete.
7. O serviço de cálculo atualiza o valor do frete na entrega.

Na modalidade terceirizada, o Adapter realiza a comunicação entre a interface interna do sistema e o serviço externo simulado.

## Tecnologias e armazenamento

- **Java:** linguagem utilizada no desenvolvimento.
- **UUID:** identificador único das entregas e dos clientes.
- **Collections:** armazenamento e gerenciamento dos dados durante a execução.

Os dados são mantidos em memória. Portanto, as entregas cadastradas e o histórico de notificações não são persistidos após o encerramento da aplicação.

## Execução

O ponto de entrada da aplicação é a classe:

```java
com.easyfrete.Main
```

Execute o método `main()` dessa classe em um ambiente com suporte à execução de aplicações Java.

## Observações

O projeto possui finalidade acadêmica e demonstra a aplicação prática de padrões de projeto em um sistema de gerenciamento de entregas.

O serviço de frete terceirizado é simulado, não realizando integração com uma transportadora real. O sistema também não utiliza banco de dados ou mecanismos de persistência.