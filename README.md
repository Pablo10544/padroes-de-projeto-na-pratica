
```mermaid
classDiagram
    class Casa {
        -int quartos
        -boolean garagem
        -boolean piscina
        ~Casa(int quartos, boolean garagem, boolean piscina)
        +getQuartos() int
        +temGaragem() boolean
        +temPiscina() boolean
    }

    class Builder {
        -int quartos
        -boolean garagem
        -boolean piscina
        +quartos(int quartos) Builder
        +garagem(boolean garagem) Builder
        +piscina(boolean piscina) Builder
        +build() Casa
    }

    class Diretor {
        -Builder builder
        +Diretor(Builder builder)
        +simples() Casa
        +completa() Casa
    }

    class Main {
        -Main()
        +main(String[] args)$ void
    }

    Diretor "0..*" --> "1" Builder : usa
    Builder ..> Casa : cria
    Diretor ..> Casa : retorna
    Main ..> Builder : instancia
    Main ..> Diretor : instancia
    Main ..> Casa : utiliza
```
