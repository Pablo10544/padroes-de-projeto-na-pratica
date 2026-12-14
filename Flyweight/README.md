
```mermaid
classDiagram
    class Tipo {
        -String nome
        -String cor
        ~Tipo(String nome, String cor)
        +getNome() String
        +getCor() String
    }

    class Fabrica {
        -Map tipos
        +getTipo(String nome, String cor) Tipo
        +getTotal() int
    }

    class Arvore {
        -int x
        -int y
        -Tipo tipo
        +Arvore(int x, int y, Tipo tipo)
        +getX() int
        +getY() int
        +getTipo() Tipo
    }

    class Bosque {
        -Fabrica fabrica
        -List~Arvore~ arvores
        +Bosque(Fabrica fabrica)
        +plantar(int x, int y, String nome, String cor) Arvore
        +getArvores() List~Arvore~
    }

    Bosque "0..*" --> "1" Fabrica : usa
    Bosque "1" *-- "0..*" Arvore : armazena
    Fabrica "1" o-- "0..*" Tipo : compartilha
    Arvore "0..*" --> "1" Tipo : referencia
```
