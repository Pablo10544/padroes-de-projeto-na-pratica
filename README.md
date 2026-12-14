# Padrões de Projeto na Prática

Coleção de exemplos Java dos 23 padrões GoF, com uma variação de Visitor e cinco projetos de integração. Cada projeto tem uma pasta na raiz e pode ser aberto separadamente.

## Exemplos de padrões

| Projeto | Diagrama |
| --- | --- |
| [`AbstractFactory`](AbstractFactory/) | [Abstract Factory](#abstract-factory) |
| [`Adapter`](Adapter/) | [Adapter](#adapter) |
| [`Bridge`](Bridge/) | [Bridge](#bridge) |
| [`Builder`](Builder/) | [Builder](#builder) |
| [`ChainOfResponsability`](ChainOfResponsability/) | [Chain of Responsibility](#chain-of-responsibility) |
| [`Command`](Command/) | [Command](#command) |
| [`Composite`](Composite/) | [Composite](#composite) |
| [`Decorator`](Decorator/) | [Decorator](#decorator) |
| [`Facade`](Facade/) | [Facade](#facade) |
| [`FactoryMethod`](FactoryMethod/) | [Factory Method](#factory-method) |
| [`Flyweight`](Flyweight/) | [Flyweight](#flyweight) |
| [`ImprovedVisitor`](ImprovedVisitor/) | [Visitor com múltiplos formatos](#visitor-com-múltiplos-formatos) |
| [`Interpreter`](Interpreter/) | [Interpreter](#interpreter) |
| [`Iterator`](Iterator/) | [Iterator](#iterator) |
| [`Mediator`](Mediator/) | [Mediator](#mediator) |
| [`Memento`](Memento/) | [Memento](#memento) |
| [`MethodTemplate`](MethodTemplate/) | [Template Method](#template-method) |
| [`Observer`](Observer/) | [Observer](#observer) |
| [`Prototype`](Prototype/) | [Prototype](#prototype) |
| [`Proxy`](Proxy/) | [Proxy](#proxy) |
| [`Singleton`](Singleton/) | [Singleton](#singleton) |
| [`State`](State/) | [State](#state) |
| [`Strategy`](Strategy/) | [Strategy](#strategy) |
| [`Visitor`](Visitor/) | [Visitor](#visitor) |

### Abstract Factory

O restaurante recebe uma fábrica que cria o prato principal e a bebida do mesmo cardápio.

```mermaid
classDiagram
    class RestaurantFactoryAbstrata {
        <<interface>>
    }
    class PratoPrincipal {
        <<interface>>
    }
    class Bebida {
        <<interface>>
    }
    Restaurante ..> RestaurantFactoryAbstrata : recebe
    Restaurante --> PratoPrincipal
    Restaurante --> Bebida
    RestaurantFactoryAbstrata <|.. FabricaRestauranteItaliano
    RestaurantFactoryAbstrata <|.. FabricaRestauranteJapones
    FabricaRestauranteItaliano ..> Macarrao : cria
    FabricaRestauranteJapones ..> Sushi : cria
    FabricaRestauranteItaliano ..> Suco : cria
    FabricaRestauranteJapones ..> Refrigerante : cria
    PratoPrincipal <|.. Macarrao
    PratoPrincipal <|.. Sushi
    Bebida <|.. Refrigerante
    Bebida <|.. Suco
```

### Adapter

O termômetro lê o contrato `Sensor`, implementado por um adaptador que converte a leitura em Fahrenheit.

```mermaid
classDiagram
    class Sensor {
        <<interface>>
    }
    Termometro --> Sensor : consulta
    Sensor <|.. Adapter
    Adapter --> SensorF : converte a leitura
```

### Bridge

O tipo de notificação e o canal de envio podem variar independentemente.

```mermaid
classDiagram
    class CanalEnvio {
        <<interface>>
    }
    Notificacao <|-- NotificacaoSimples
    Notificacao <|-- NotificacaoUrgente
    Notificacao --> CanalEnvio : envia por
    CanalEnvio <|.. Email
    CanalEnvio <|.. SMS
```

### Builder

O diretor usa o builder para montar versões de `Casa` com diferentes configurações.

```mermaid
classDiagram
    class Builder {
        +quartos(int quartos) Builder
        +garagem(boolean garagem) Builder
        +piscina(boolean piscina) Builder
        +build() Casa
    }
    Diretor --> Builder : configura
    Builder ..> Casa : cria
```

### Chain of Responsibility

Cada aprovador examina a despesa e pode encaminhá-la ao próximo nível da cadeia.

```mermaid
classDiagram
    class Aprovador {
        <<abstract>>
    }
    Aprovador <|-- Supervisor
    Aprovador <|-- Gerente
    Aprovador <|-- Diretor
    Aprovador --> "0..1" Aprovador : próximo
    Aprovador ..> Despesa : examina
    Aprovador ..> ResultadoAprovacao : retorna
```

### Command

O controle executa o comando selecionado. Cada comando delega sua ação à luz.

```mermaid
classDiagram
    class Comando {
        <<interface>>
        +executar()
    }
    Controle --> Comando : executa
    Comando <|.. Ligar
    Comando <|.. Desligar
    Ligar --> Luz : liga
    Desligar --> Luz : desliga
```

### Composite

Arquivos e pastas compartilham o contrato `Item`. Cada pasta pode conter arquivos e outras pastas.

```mermaid
classDiagram
    class Item {
        <<interface>>
    }
    Item <|.. Arquivo
    Item <|.. Pasta
    Pasta o-- "0..*" Item : contém
```

### Decorator

O decorador mantém uma notificação e permite acrescentar envio por SMS à operação delegada.

```mermaid
classDiagram
    class Notificacao {
        <<interface>>
    }
    class NotificacaoDecorator {
        <<abstract>>
    }
    Notificacao <|.. NotificacaoEmail
    Notificacao <|.. NotificacaoDecorator
    NotificacaoDecorator <|-- NotificacaoSMS
    NotificacaoDecorator --> Notificacao : envolve
```

### Facade

A fachada coordena os três subsistemas do cinema.

```mermaid
classDiagram
    CinemaFacade --> Iluminacao : ajusta
    CinemaFacade --> Projetor : controla
    CinemaFacade --> Reprodutor : controla
```

### Factory Method

A fábrica estática resolve o tipo de transporte pelo nome e retorna a implementação pelo contrato `ITransporte`.

```mermaid
classDiagram
    class ITransporte {
        <<interface>>
    }
    class TransporteFactory {
        +obterTransporte(String transporte) ITransporte$
    }
    Main ..> TransporteFactory : solicita
    TransporteFactory ..> ITransporte : retorna
    ITransporte <|.. TransporteAviao
    ITransporte <|.. TransporteCarro
    ITransporte <|.. TransporteMoto
```

### Flyweight

Árvores mantêm coordenadas próprias e reutilizam o mesmo `Tipo` para uma combinação de nome e cor.

```mermaid
classDiagram
    Bosque --> Fabrica : consulta
    Bosque o-- "0..*" Arvore : reúne
    Fabrica o-- "0..*" Tipo : reutiliza
    Arvore --> Tipo : referencia
```

### Visitor com múltiplos formatos

Alunos, professores e funcionários aceitam visitantes que formatam os dados em texto ou JSON.

```mermaid
classDiagram
    class Pessoa {
        <<interface>>
    }
    class Visitor {
        <<interface>>
    }
    Pessoa <|.. Aluno
    Pessoa <|.. Professor
    Pessoa <|.. Funcionario
    Aluno --> Curso
    Pessoa ..> Visitor : aceita
    Visitor <|.. PessoaVisitor
    Visitor <|.. JsonVisitor
    Visitor ..> Aluno : visita
    Visitor ..> Professor : visita
    Visitor ..> Funcionario : visita
```

### Interpreter

A calculadora delega a expressão ao interpretador aritmético, que seleciona um objeto de interpretação.

```mermaid
classDiagram
    class InterpretadorExpressao {
        <<interface>>
        +interpretar() double
    }
    Calculadora --> InterpretadorExpressoesAritmeticas
    InterpretadorExpressoesAritmeticas --> InterpretadorExpressao : delega
    InterpretadorExpressao <|.. InterpretadorExpressoesAritmeticas
    InterpretadorExpressao <|.. Numero
    InterpretadorExpressao <|.. Adicao
    InterpretadorExpressao <|.. Subtracao
    InterpretadorExpressao <|.. Multiplicacao
    InterpretadorExpressao <|.. Divisao
```

### Iterator

A playlist fornece um iterador dedicado que percorre as músicas em ordem.

```mermaid
classDiagram
    class Iterable {
        <<interface>>
    }
    class Iterator {
        <<interface>>
    }
    Iterable <|.. Playlist
    Iterator <|.. PlaylistIterator
    Playlist ..> PlaylistIterator : cria
```

### Mediator

O usuário envia mensagens ao mediador. A sala de chat decide a quem entregá-las.

```mermaid
classDiagram
    class Mediator {
        <<interface>>
    }
    Mediator <|.. SalaChat
    Usuario --> Mediator : envia mensagens
    SalaChat o-- "0..*" Usuario : distribui mensagens
```

### Memento

O editor captura o texto em `Editor.Estado`. O histórico armazena esses estados para desfazer alterações.

```mermaid
classDiagram
    class EditorEstado["Editor.Estado"]
    Editor ..> EditorEstado : salva e restaura
    Historico --> Editor : opera
    Historico o-- "0..*" EditorEstado : guarda
```

### Template Method

O preparo da bebida segue a sequência definida na classe-base, com etapas especializadas por café e chá.

```mermaid
classDiagram
    class BebidaQuente {
        <<abstract>>
    }
    BebidaQuente <|-- Cafe
    BebidaQuente <|-- Cha
```

### Observer

O aeroporto observa mudanças publicadas por aviões via `Observable` e `Observer` do Java.

```mermaid
classDiagram
    class Observer {
        <<interface>>
    }
    Observable <|-- Aviao
    Observer <|.. Aeroporto
    Observable --> "0..*" Observer : notifica
    Aeroporto ..> Aviao : acompanha
```

### Prototype

O documento implementa o contrato de cópia e clona as partes para que o novo documento possa ser alterado de forma independente.

```mermaid
classDiagram
    class Proto {
        <<interface>>
    }
    Proto <|.. Doc
    Doc o-- "0..*" Parte : copia as partes
    Main ..> Doc : usa
```

### Proxy

O proxy oferece o mesmo contrato de arquivo que o acesso ao disco e carrega os dados quando solicitados.

```mermaid
classDiagram
    class Arquivo {
        <<interface>>
    }
    Arquivo <|.. Proxy
    Arquivo <|.. Disco
    Proxy --> "0..1" Disco : carrega sob demanda
```

### Singleton

O logger mantém a instância compartilhada que concentra os registros de erros e avisos.

```mermaid
classDiagram
    class Logger {
        -Logger instance$
        -Logger()
        +getInstance() Logger$
    }
    Logger --> "0..1" Logger : instância compartilhada
```

### State

O documento delega operações ao estado atual. Os estados concretos controlam as transições.

```mermaid
classDiagram
    class State {
        <<interface>>
    }
    DocumentContext --> State : delega operações
    State <|.. DraftState
    State <|.. InReviewState
    State <|.. PublishedState
```

### Strategy

O pedido delega o cálculo de frete à estratégia selecionada.

```mermaid
classDiagram
    class FreteStrategy {
        <<interface>>
    }
    Pedido --> FreteStrategy : calcula frete
    FreteStrategy <|.. FreteNormal
    FreteStrategy <|.. FreteExpresso
    FreteStrategy <|.. RetiradaNaLoja
```

### Visitor

O acervo reúne publicações que aceitam visitantes para operações de catálogo e preço.

```mermaid
classDiagram
    class Publicacao {
        <<interface>>
    }
    class VisitantePublicacao {
        <<interface>>
    }
    Acervo o-- "0..*" Publicacao : reúne
    Publicacao <|.. Livro
    Publicacao <|.. Revista
    Publicacao ..> VisitantePublicacao : aceita
    VisitantePublicacao <|.. VisitanteCatalogo
    VisitantePublicacao <|.. VisitantePreco
    VisitantePublicacao ..> Livro : visita
    VisitantePublicacao ..> Revista : visita
```

## Projetos de integração

| Projeto | Diagrama |
| --- | --- |
| [`IntegracaoDePadroes-01`](IntegracaoDePadroes-01/) | [Integração de frete](#integração-de-frete) |
| [`IntegracaoDePadroes-02`](IntegracaoDePadroes-02/) | [Integração de Observer e State](#integração-de-observer-e-state) |
| [`IntegracaoDePadroes-03`](IntegracaoDePadroes-03/) | [Integração de fábricas com Bridge](#integração-de-fábricas-com-bridge) |
| [`IntegracaoDePadroes-04`](IntegracaoDePadroes-04/) | [Integração de Singleton e fábricas](#integração-de-singleton-e-fábricas) |
| [`IntegracaoDePadroes-05`](IntegracaoDePadroes-05/) | [Integração de padrões no marketplace de delivery](#integração-de-padrões-no-marketplace-de-delivery) |

### Integração de frete

O processamento de entrega combina Template Method, Factory Method e Strategy. As estratégias consultam as tarifas compartilhadas pelo Singleton.

```mermaid
classDiagram
    class ProcessadorEntrega {
        <<abstract>>
        +processar(Pedido pedido) ResumoEntrega
        #criarCalculoFrete() CalculoFrete
    }
    class CalculoFrete {
        <<interface>>
    }
    ProcessadorEntrega <|-- ProcessadorEconomico
    ProcessadorEntrega <|-- ProcessadorExpresso
    ProcessadorEntrega ..> CalculoFrete : delega cálculo
    ProcessadorEntrega ..> ResumoEntrega : produz
    ProcessadorEconomico ..> FreteEconomico : cria
    ProcessadorExpresso ..> FreteExpresso : cria
    CalculoFrete <|.. FreteEconomico
    CalculoFrete <|.. FreteExpresso
    FreteEconomico ..> TarifasFrete : consulta
    FreteExpresso ..> TarifasFrete : consulta
```

### Integração de Observer e State

O pedido delega transições aos objetos de estado e notifica os observadores quando o status muda.

```mermaid
classDiagram
    class StatusPedido {
        <<abstract>>
    }
    class Observer {
        <<interface>>
    }
    Pedido --> StatusPedido : estado atual
    Pedido --> "0..*" Observer : notifica
    StatusPedido <|-- StatusRecebido
    StatusPedido <|-- StatusProcessando
    StatusPedido <|-- StatusEnviado
    StatusPedido <|-- StatusDevolvido
    Observer <|.. ContadorTransacaoStatusObserver
```

### Integração de fábricas com Bridge

Inclui uma ponte entre os contratos e as implementações que geram o documento, além das fábricas para pessoas físicas e jurídicas.

```mermaid
classDiagram
    class IFabricaAbstrata {
        <<interface>>
    }
    class IContrato {
        <<interface>>
    }
    class IProcuracao {
        <<interface>>
    }
    Cliente ..> IFabricaAbstrata : recebe
    Cliente --> IContrato
    Cliente --> IProcuracao
    FactoryMethod ..> FabricaPF : obtém instância
    FactoryMethod ..> FabricaPJ : obtém instância
    IFabricaAbstrata <|.. FabricaPF
    IFabricaAbstrata <|.. FabricaPJ
    FabricaPF ..> ContratoPF : cria
    FabricaPF ..> ProcuracaoPF : cria
    FabricaPJ ..> ContratoPJ : cria
    FabricaPJ ..> ProcuracaoPJ : cria
    IContrato <|.. ContratoPF
    IContrato <|.. ContratoPJ
    IProcuracao <|.. ProcuracaoPF
    IProcuracao <|.. ProcuracaoPJ
    class ContratoImplementacao {
        <<interface>>
    }
    ContratoPF --> ContratoImplementacao : delega
    ContratoPJ --> ContratoImplementacao : delega
    ContratoImplementacao <|.. ContratoImplementacaoPF
    ContratoImplementacao <|.. ContratoImplementacaoPJ
```

### Integração de Singleton e fábricas

A seleção por tipo retorna uma fábrica Singleton para criar a família de contratos e procurações correspondente.

```mermaid
classDiagram
    class IFabricaAbstrata {
        <<interface>>
    }
    class IContrato {
        <<interface>>
    }
    class IProcuracao {
        <<interface>>
    }
    Cliente ..> IFabricaAbstrata : recebe
    Cliente --> IContrato
    Cliente --> IProcuracao
    FactoryMethod ..> FabricaPF : obtém instância
    FactoryMethod ..> FabricaPJ : obtém instância
    IFabricaAbstrata <|.. FabricaPF
    IFabricaAbstrata <|.. FabricaPJ
    FabricaPF ..> ContratoPF : cria
    FabricaPF ..> ProcuracaoPF : cria
    FabricaPJ ..> ContratoPJ : cria
    FabricaPJ ..> ProcuracaoPJ : cria
    IContrato <|.. ContratoPF
    IContrato <|.. ContratoPJ
    IProcuracao <|.. ProcuracaoPF
    IProcuracao <|.. ProcuracaoPJ
```

### Integração de padrões no marketplace de delivery

O checkout coordena a validação, o pagamento e a entrega. O pedido publica as mudanças de estado para a central que coordena estoque, despacho e notificações.

```mermaid
flowchart TD
    Carrinho --> CheckoutFacade
    CheckoutFacade --> Pedido
    CheckoutFacade --> ProcessadorPedido
    ProcessadorPedido --> ValidadorPedido
    ProcessadorPedido --> GatewayPagamento
    ProcessadorPedido --> CentralOperacoes
    Pedido -->|"notifica mudanças de estado"| CentralOperacoes
    CentralOperacoes --> EstoqueService
    CentralOperacoes --> EntregaService
    CentralOperacoes --> NotificacaoService
```
