import java.util.Objects;

public final class Diretor {
    private final Builder builder;

    public Diretor(Builder builder) {
        this.builder = Objects.requireNonNull(builder, "Informe um builder.");
    }

    public Casa simples() {
        return builder.quartos(2).garagem(false).piscina(false).build();
    }

    public Casa completa() {
        return builder.quartos(4).garagem(true).piscina(true).build();
    }
}
