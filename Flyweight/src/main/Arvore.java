import java.util.Objects;

/** Contexto: guarda a posicao extrinseca e referencia o tipo compartilhado. */
public final class Arvore {
    private final int x;
    private final int y;
    private final Tipo tipo;

    public Arvore(int x, int y, Tipo tipo) {
        this.x = x;
        this.y = y;
        this.tipo = Objects.requireNonNull(tipo, "tipo");
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Tipo getTipo() {
        return tipo;
    }
}
