
```mermaid
classDiagram
    class Aprovador {
        <<abstract>>
        -BigDecimal limite
        -Aprovador proximo
        +aprovar(Despesa despesa) ResultadoAprovacao
        #getResultado() ResultadoAprovacao
    }
    class Supervisor
    class Gerente
    class Diretor
    class Despesa {
        -BigDecimal valor
        +getValor() BigDecimal
    }
    class ResultadoAprovacao {
        <<enumeration>>
        APROVADA_PELO_SUPERVISOR
        APROVADA_PELO_GERENTE
        APROVADA_PELO_DIRETOR
        NAO_APROVADA
    }
    Aprovador <|-- Supervisor
    Aprovador <|-- Gerente
    Aprovador <|-- Diretor
    Aprovador "0..*" --> "0..1" Aprovador : proximo
    Aprovador ..> Despesa : recebe
    Aprovador ..> ResultadoAprovacao : retorna
```
