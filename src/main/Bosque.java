import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Cliente que solicita os tipos a fabrica ao plantar. */
public final class Bosque {
    private final Fabrica fabrica;
    private final List<Arvore> arvores = new ArrayList<>();

    public Bosque(Fabrica fabrica) {
        this.fabrica = Objects.requireNonNull(fabrica, "fabrica");
    }

    public Arvore plantar(int x, int y, String nome, String cor) {
        Tipo tipo = fabrica.getTipo(nome, cor);
        Arvore arvore = new Arvore(x, y, tipo);
        arvores.add(arvore);
        return arvore;
    }

    public List<Arvore> getArvores() {
        return Collections.unmodifiableList(arvores);
    }
}
