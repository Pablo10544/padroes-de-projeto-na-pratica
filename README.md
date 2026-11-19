```mermaid
classDiagram
    class Item {
        <<interface>>
        +nome() String
        +tamanho() long
    }

    class Arquivo {
        -String nome
        -long tamanho
        +Arquivo(String nome, long tamanho)
        +nome() String
        +tamanho() long
    }

    class Pasta {
        -String nome
        -List~Item~ itens
        +Pasta(String nome)
        +adicionar(Item item) void
        +remover(Item item) boolean
        +itens() List~Item~
        +nome() String
        +tamanho() long
        -contem(Item alvo) boolean
    }

    Item <|.. Arquivo
    Item <|.. Pasta
    Pasta "0..*" o-- "0..*" Item : itens
```
