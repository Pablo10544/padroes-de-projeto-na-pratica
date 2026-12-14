
```mermaid
classDiagram
    class Calculadora {
        -InterpretadorExpressoesAritmeticas interpretador
        +Calculadora(String expressao)
        +calcular() double
    }

    class InterpretadorExpressao {
        <<interface>>
        +interpretar() double
    }

    class InterpretadorExpressoesAritmeticas {
        -InterpretadorExpressao interpretadorInicial
        +InterpretadorExpressoesAritmeticas(String contexto)
        +interpretar() double
    }

    class Numero {
        -double numero
        +Numero(double numero)
        +interpretar() double
        +getNumero() double
    }

    class Adicao {
        -double x
        -double y
        +Adicao(Numero elementoEsquerda, Numero elementoDireita)
        +interpretar() double
    }

    class Subtracao {
        -double x
        -double y
        +Subtracao(Numero elementoEsquerda, Numero elementoDireita)
        +interpretar() double
    }

    class Multiplicacao {
        -double x
        -double y
        +Multiplicacao(Numero elementoEsquerda, Numero elementoDireita)
        +interpretar() double
    }

    class Divisao {
        -double x
        -double y
        +Divisao(Numero elementoEsquerda, Numero elementoDireita)
        +interpretar() double
    }

    Calculadora "1" *-- "1" InterpretadorExpressoesAritmeticas : interpretador
    InterpretadorExpressoesAritmeticas "1" *-- "1" InterpretadorExpressao : interpretadorInicial

    InterpretadorExpressao <|.. InterpretadorExpressoesAritmeticas
    InterpretadorExpressao <|.. Numero
    InterpretadorExpressao <|.. Adicao
    InterpretadorExpressao <|.. Subtracao
    InterpretadorExpressao <|.. Multiplicacao
    InterpretadorExpressao <|.. Divisao

    InterpretadorExpressoesAritmeticas ..> Numero : cria
    InterpretadorExpressoesAritmeticas ..> Adicao : cria
    InterpretadorExpressoesAritmeticas ..> Subtracao : cria
    InterpretadorExpressoesAritmeticas ..> Multiplicacao : cria
    InterpretadorExpressoesAritmeticas ..> Divisao : cria

    Adicao ..> Numero : recebe operandos
    Subtracao ..> Numero : recebe operandos
    Multiplicacao ..> Numero : recebe operandos
    Divisao ..> Numero : recebe operandos
```
