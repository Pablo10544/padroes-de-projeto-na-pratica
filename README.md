
```mermaid
classDiagram
    class Proto {
        <<interface>>
        +copiar() Proto
    }

    class Doc {
        -String titulo
        -List~Parte~ partes
        +Doc(String titulo)
        -Doc(Doc origem)
        +copiar() Doc
        +getTitulo() String
        +setTitulo(String titulo) void
        +adicionar(String texto) void
        +getPartes() List~Parte~
    }

    class Parte {
        -String texto
        +Parte(String texto)
        +getTexto() String
        +setTexto(String texto) void
    }

    class Main {
        +main(String[] args)$ void
    }

    Proto <|.. Doc : implementa
    Doc "1" *-- "0..*" Parte : contem
    Main ..> Doc : cria e copia
    Main ..> Parte : altera texto
```
