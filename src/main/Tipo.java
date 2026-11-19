import java.util.Objects;

/** Estado intrinseco, imutavel e compartilhado entre as arvores. */
public final class Tipo {
    private final String nome;
    private final String cor;

    Tipo(String nome, String cor) {
        this.nome = Objects.requireNonNull(nome, "nome");
        this.cor = Objects.requireNonNull(cor, "cor");
    }

    public String getNome() {
        return nome;
    }

    public String getCor() {
        return cor;
    }
}
