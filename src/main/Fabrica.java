import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Mantem um unico tipo para cada combinacao de nome e cor. */
public final class Fabrica {
    private final Map<List<String>, Tipo> tipos = new HashMap<>();

    public Tipo getTipo(String nome, String cor) {
        Objects.requireNonNull(nome, "nome");
        Objects.requireNonNull(cor, "cor");
        List<String> chave = Arrays.asList(nome, cor);
        return tipos.computeIfAbsent(chave, item -> new Tipo(nome, cor));
    }

    public int getTotal() {
        return tipos.size();
    }
}
