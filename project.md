## 2. Entendendo o projeto e a necessidade dos padrões

### 2.1 Visão geral do sistema

O EasyFrete é um sistema de gerenciamento de entregas desenvolvido em Java. Sua finalidade é permitir o cadastro de clientes e entregas, o cálculo de fretes por diferentes modalidades e o acompanhamento das alterações de status.

O sistema trabalha com quatro modalidades de entrega:

- **Econômica:** utiliza uma fórmula própria de cálculo.
- **Expressa:** utiliza uma fórmula diferente, com custo maior.
- **Agendada:** possui outra regra específica de cálculo.
- **Terceirizada:** simula a utilização de um serviço externo para calcular o frete.

Além disso, o sistema permite consultar entregas, atualizar seus status e acompanhar o histórico dessas alterações.

Os dados são armazenados em memória durante a execução, sem utilização de banco de dados.

### 2.2 Por que utilizar padrões de projeto?

Durante o desenvolvimento, alguns problemas de organização e manutenção podem surgir naturalmente.

Por exemplo, imagine que todas as fórmulas de cálculo de frete fossem implementadas dentro de um único método, utilizando vários `if` ou `switch`. A cada nova modalidade, esse método precisaria ser alterado, tornando-se cada vez maior e mais difícil de manter.

O mesmo problema poderia acontecer com as notificações: se o próprio serviço de entregas precisasse exibir mensagens, registrar histórico e futuramente enviar e-mails, ele passaria a acumular responsabilidades diferentes.

Os padrões de projeto oferecem soluções conhecidas para esses tipos de problemas. Eles ajudam a organizar responsabilidades, reduzir dependências entre classes e facilitar futuras alterações.

No EasyFrete, foram utilizados seis padrões: Builder, Factory Method, Adapter, Proxy, Strategy e Observer.

### 2.3 Builder — Construção de objetos

**Problema:** uma entrega possui vários atributos, como cliente, origem, destino, peso, distância e modalidade. Criar esse objeto diretamente por um construtor com muitos parâmetros pode dificultar a leitura e aumentar a possibilidade de erros na ordem dos argumentos.

**Solução convencional:** utilizar um construtor com todos os parâmetros ou criar o objeto e preencher seus atributos individualmente.

**Limitação:** o construtor pode ficar pouco legível, enquanto o preenchimento individual pode deixar o objeto parcialmente configurado.

**Solução adotada:** o Builder permite construir uma entrega progressivamente, utilizando métodos encadeados e realizando validações antes de finalizar a criação.

A classe `EntregaBuilder` é responsável por essa construção, enquanto `Entrega` representa o objeto final.

Exemplo:

```java
Entrega entrega = new EntregaBuilder()
    .cliente(cliente)
    .origem(origem)
    .destino(destino)
    .peso(peso)
    .distancia(distancia)
    .tipo(tipo)
    .build();
```

**Por que Builder e não Factory Method?**

Os dois padrões são criacionais, mas possuem objetivos diferentes. Builder é adequado quando precisamos montar um objeto informando seus atributos progressivamente. Factory Method é mais adequado quando queremos delegar a criação de diferentes tipos de objetos.

Neste caso, o Builder foi escolhido porque o foco está na construção organizada de uma entrega.

### 2.4 Factory Method — Criação de objetos

**Problema:** o sistema possui diferentes modalidades de frete, cada uma representada por uma implementação específica de cálculo. O código responsável por solicitar um cálculo não deveria precisar conhecer todos os detalhes de criação dessas implementações.

**Solução convencional:** utilizar um `switch` ou vários `if` para instanciar diretamente cada classe de cálculo.

**Limitação:** o código responsável pela escolha também ficaria responsável pela criação dos objetos concretos, aumentando sua dependência em relação às implementações.

**Solução adotada:** o Factory Method delega a criação dos objetos para classes específicas.

A classe abstrata `CriadorCalculoFrete` define o método `criarCalculoFrete()`. Suas subclasses implementam esse método, retornando a implementação correspondente à modalidade.

Entre os criadores estão:

- `CriadorFreteEconomico`;
- `CriadorFreteExpresso`;
- `CriadorFreteAgendado`;
- `CriadorFreteTerceirizado`.

**Por que Factory Method e não simplesmente Strategy?**

Os padrões não são substitutos um do outro.

O Strategy define diferentes algoritmos para executar uma operação. O Factory Method define como os objetos que representam esses algoritmos serão criados.

No EasyFrete, o Factory Method cria a estratégia adequada, enquanto o Strategy é responsável pelo cálculo propriamente dito.

### 2.5 Adapter — Integração com serviço externo

**Problema:** a aplicação utiliza internamente a interface `CalculoFrete`, que recebe um objeto `Entrega`. Entretanto, o serviço externo simulado possui uma interface diferente, recebendo parâmetros separados, como peso e CEPs de origem e destino.

**Solução convencional:** modificar o código interno para trabalhar diretamente com a interface do serviço externo ou espalhar adaptações pelos pontos que utilizam esse serviço.

**Limitação:** isso aumentaria o acoplamento entre o sistema e a integração externa. Uma alteração na interface do serviço poderia exigir mudanças em diferentes partes da aplicação.

**Solução adotada:** o Adapter funciona como um intermediário entre as duas interfaces.

A classe `FreteTerceirizadoAdapter` implementa `CalculoFrete`, recebe uma `Entrega`, extrai os dados necessários e chama o método do `ServicoExternoFrete`.

Assim, o restante da aplicação continua utilizando a mesma interface interna, independentemente da origem do cálculo.

**Por que Adapter e não Proxy?**

O Adapter é utilizado quando precisamos compatibilizar interfaces diferentes. Já o Proxy mantém a mesma interface do objeto original e controla o acesso a ele.

Como o problema do serviço terceirizado é a incompatibilidade entre interfaces, Adapter é a escolha adequada.

### 2.6 Proxy — Controle de acesso

**Problema:** antes de executar um cálculo, é necessário garantir que a entrega e seus dados essenciais estejam válidos.

**Solução convencional:** colocar as validações dentro de cada implementação de cálculo ou repetir as verificações em todos os pontos que solicitam a operação.

**Limitação:** isso pode duplicar código e espalhar responsabilidades de validação pelas diferentes estratégias.

**Solução adotada:** a classe `CalculoFreteProxy` implementa a mesma interface `CalculoFrete` e mantém uma referência para o objeto responsável pelo cálculo real.

Antes de encaminhar a operação, verifica se a entrega foi informada, se o peso é positivo e se os endereços de origem e destino existem.

Se as verificações forem aprovadas, a chamada é delegada à implementação real.

**Por que Proxy e não Decorator?**

Os dois padrões podem envolver um objeto e implementar a mesma interface. A diferença está na intenção.

O Proxy tem como objetivo controlar o acesso ao objeto, enquanto o Decorator busca adicionar responsabilidades ou comportamentos ao objeto original.

Como a implementação do EasyFrete realiza verificações antes de permitir a execução do cálculo, Proxy é a classificação mais adequada.

**Observação:** esse é um dos padrões menos indispensáveis no projeto. Como o `EntregaBuilder` já realiza algumas validações, existe uma sobreposição de responsabilidades. Ainda assim, o Proxy pode funcionar como uma proteção adicional caso uma entrega seja criada por outro caminho.

### 2.7 Strategy — Diferentes algoritmos de cálculo

**Problema:** cada modalidade de entrega possui uma fórmula própria para calcular o frete. Concentrar todas essas fórmulas em um único método exigiria condicionais para identificar a modalidade e executar o cálculo correspondente.

**Solução convencional:** utilizar estruturas condicionais, como `if` e `switch`, dentro de uma classe central de cálculo.

**Limitação:** a inclusão de novas modalidades exigiria alterações no mesmo método, aumentando seu tamanho e dificultando a manutenção.

**Solução adotada:** o Strategy encapsula cada algoritmo em uma classe independente.

A interface `CalculoFrete` define o método `calcular()`, implementado pelas classes:

- `FreteEconomico`;
- `FreteExpresso`;
- `FreteAgendado`.

Cada classe possui sua própria fórmula de cálculo. O Adapter da modalidade terceirizada também implementa essa interface, permitindo que seja utilizado de maneira uniforme.

**Por que Strategy e não State?**

Os dois padrões permitem alterar comportamentos, mas resolvem problemas diferentes.

Strategy é utilizado quando existem algoritmos alternativos e o sistema precisa selecionar qual deles utilizar. State é utilizado quando o comportamento de um objeto muda de acordo com seu estado interno.

No EasyFrete, o algoritmo depende da modalidade de entrega escolhida, e não do status da entrega. Por isso, Strategy é a escolha mais adequada.

### 2.8 Observer — Notificações de alterações

**Problema:** quando o status de uma entrega é atualizado, diferentes componentes podem precisar reagir à alteração. Por exemplo, o sistema pode exibir uma mensagem no console e registrar a mudança no histórico.

**Solução convencional:** implementar todas essas ações diretamente dentro do serviço responsável pela atualização da entrega.

**Limitação:** o serviço passaria a conhecer e executar diferentes responsabilidades. A inclusão de uma nova forma de notificação exigiria alterações nessa mesma classe.

**Solução adotada:** o Observer permite que diferentes componentes sejam notificados quando ocorre uma alteração.

A interface `EntregaObserver` define o método `atualizar()`. As classes `EntregaConsoleObserver` e `EntregaHistoricoObserver` implementam esse contrato.

O `ServicoEntrega` mantém uma lista de observadores e os notifica quando o status de uma entrega é atualizado.

Dessa forma, novos observadores podem ser adicionados sem precisar modificar a lógica principal de atualização.

**Por que Observer e não Strategy?**

Strategy seleciona um algoritmo para executar determinada operação. Observer permite notificar vários componentes interessados em um acontecimento.

No EasyFrete, a alteração do status pode gerar diferentes reações independentes. Portanto, Observer é mais adequado.

### 2.9 Considerações sobre as escolhas

Os seis padrões foram utilizados para resolver problemas diferentes dentro do sistema:

| Padrão | Responsabilidade |
|---|---|
| Builder | Organizar a construção de entregas. |
| Factory Method | Delegar a criação das implementações de cálculo. |
| Adapter | Compatibilizar a interface do serviço externo. |
| Proxy | Controlar o acesso ao cálculo por meio de validações. |
| Strategy | Separar as fórmulas de cálculo de frete. |
| Observer | Notificar componentes sobre alterações no status. |

É importante destacar que nem todos os padrões são indispensáveis para uma aplicação pequena como o EasyFrete.

O Builder poderia ser substituído por um construtor convencional, principalmente porque a quantidade de atributos da entrega ainda é administrável. O Proxy também poderia ser dispensado caso as validações fossem centralizadas em outro ponto.

Entretanto, a utilização desses padrões permite demonstrar suas aplicações práticas e compreender como cada um contribui para a organização do código.

O objetivo não é utilizar padrões apenas por utilizar, mas entender quais problemas eles resolvem, quais custos introduzem e em quais situações realmente fazem sentido.