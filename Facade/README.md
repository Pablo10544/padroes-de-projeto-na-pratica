
```mermaid
classDiagram
    class CinemaFacade {
        -Projetor projetor
        -Reprodutor reprodutor
        -Iluminacao iluminacao
        +CinemaFacade()
        +CinemaFacade(Projetor projetor, Reprodutor reprodutor, Iluminacao iluminacao)
        +assistirFilme(String filme) void
        +encerrarSessao() void
    }
    class Projetor {
        -boolean ligado
        +ligar() void
        +desligar() void
        +isLigado() boolean
    }
    class Reprodutor {
        -String filmeAtual
        +reproduzir(String filme) void
        +parar() void
        +getFilmeAtual() String
        +isReproduzindo() boolean
    }
    class Iluminacao {
        -int intensidade
        +ajustarIntensidade(int intensidade) void
        +getIntensidade() int
    }

    CinemaFacade --> "1" Projetor : coordena
    CinemaFacade --> "1" Reprodutor : coordena
    CinemaFacade --> "1" Iluminacao : coordena
```
