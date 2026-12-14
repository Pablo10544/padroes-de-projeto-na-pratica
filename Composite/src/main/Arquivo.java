import java.util.Objects;

public final class Arquivo implements Item {
    private final String nome;
    private final long tamanho;

    public Arquivo(String nome, long tamanho) {
        this.nome = Objects.requireNonNull(nome, "Nome obrigatorio");
        if (tamanho < 0) {
            throw new IllegalArgumentException("Tamanho deve ser positivo ou zero");
        }
        this.tamanho = tamanho;
    }

    @Override
    public String nome() {
        return nome;
    }

    @Override
    public long tamanho() {
        return tamanho;
    }
}
