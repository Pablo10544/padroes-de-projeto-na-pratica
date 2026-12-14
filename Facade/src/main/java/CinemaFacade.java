import java.util.Objects;

/** Oferece operacoes simples para coordenar os subsistemas do cinema. */
public class CinemaFacade {
    private final Projetor projetor;
    private final Reprodutor reprodutor;
    private final Iluminacao iluminacao;

    public CinemaFacade() {
        this(new Projetor(), new Reprodutor(), new Iluminacao());
    }

    public CinemaFacade(Projetor projetor, Reprodutor reprodutor, Iluminacao iluminacao) {
        this.projetor = Objects.requireNonNull(projetor, "Informe o projetor.");
        this.reprodutor = Objects.requireNonNull(reprodutor, "Informe o reprodutor.");
        this.iluminacao = Objects.requireNonNull(iluminacao, "Informe a iluminacao.");
    }

    public void assistirFilme(String filme) {
        // Valida antes de alterar qualquer subsistema.
        if (filme == null || filme.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome do filme.");
        }
        projetor.ligar();
        iluminacao.ajustarIntensidade(10);
        reprodutor.reproduzir(filme);
    }

    public void encerrarSessao() {
        reprodutor.parar();
        projetor.desligar();
        iluminacao.ajustarIntensidade(100);
    }
}
