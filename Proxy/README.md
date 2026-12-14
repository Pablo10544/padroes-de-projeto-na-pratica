
```mermaid
classDiagram
    class Arquivo {
        <<interface>>
        +ler() byte[]
    }
    class Disco {
        -Path caminho
        +Disco(Path caminho)
        +ler() byte[]
    }
    class Proxy {
        -Path caminho
        -Disco disco
        -byte[] dados
        +Proxy(Path caminho)
        +ler() byte[]
    }

    Arquivo <|.. Disco
    Arquivo <|.. Proxy
    Proxy "0..1" *-- "0..1" Disco : cria e mantém
```
