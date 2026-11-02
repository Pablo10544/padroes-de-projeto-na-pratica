
```mermaid
classDiagram
    class Pedido {
        <<record>>
        +BigDecimal pesoKg
        +BigDecimal valorProdutos
    }
    class ResumoEntrega {
        <<record>>
        +BigDecimal valorProdutos
        +BigDecimal frete
        +BigDecimal total
    }
    class ProcessadorEntrega {
        <<abstract>>
        +processar(Pedido pedido) ResumoEntrega
        #criarCalculoFrete() CalculoFrete
        -validar(Pedido pedido) void
    }
    class ProcessadorEconomico {
        #criarCalculoFrete() CalculoFrete
    }
    class ProcessadorExpresso {
        #criarCalculoFrete() CalculoFrete
    }
    class CalculoFrete {
        <<interface>>
        +calcular(Pedido pedido) BigDecimal
    }
    class FreteEconomico {
        +calcular(Pedido pedido) BigDecimal
    }
    class FreteExpresso {
        +calcular(Pedido pedido) BigDecimal
    }
    class TarifasFrete {
        <<Singleton>>
        -TarifasFrete INSTANCIA$
        -BigDecimal tarifaEconomicaPorKg
        -BigDecimal tarifaExpressaPorKg
        -BigDecimal adicionalExpresso
        -TarifasFrete()
        +getInstancia() TarifasFrete$
        +tarifaEconomicaPorKg() BigDecimal
        +tarifaExpressaPorKg() BigDecimal
        +adicionalExpresso() BigDecimal
    }

    ProcessadorEntrega <|-- ProcessadorEconomico
    ProcessadorEntrega <|-- ProcessadorExpresso
    CalculoFrete <|.. FreteEconomico
    CalculoFrete <|.. FreteExpresso
    ProcessadorEntrega ..> Pedido : valida
    ProcessadorEntrega ..> CalculoFrete : usa Strategy
    ProcessadorEntrega ..> ResumoEntrega : cria
    CalculoFrete ..> Pedido : recebe
    ProcessadorEconomico ..> FreteEconomico : cria
    ProcessadorExpresso ..> FreteExpresso : cria
    FreteEconomico ..> TarifasFrete : consulta
    FreteExpresso ..> TarifasFrete : consulta
```

