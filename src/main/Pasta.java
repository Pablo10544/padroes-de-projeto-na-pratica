import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Pasta implements Item {
    private final String nome;
    private final List<Item> itens = new ArrayList<>();

    public Pasta(String nome) {
        this.nome = Objects.requireNonNull(nome, "Nome obrigatorio");
    }

    public void adicionar(Item item) {
        Objects.requireNonNull(item, "Item obrigatorio");
        if (item == this || (item instanceof Pasta && ((Pasta) item).contem(this))) {
            throw new IllegalArgumentException("Uma pasta nao pode formar ciclos");
        }
        itens.add(item);
    }

    public boolean remover(Item item) {
        return itens.remove(item);
    }

    public List<Item> itens() {
        return Collections.unmodifiableList(new ArrayList<>(itens));
    }

    @Override
    public String nome() {
        return nome;
    }

    @Override
    public long tamanho() {
        long total = 0;
        for (Item item : itens) {
            total = Math.addExact(total, item.tamanho());
        }
        return total;
    }

    private boolean contem(Item alvo) {
        for (Item item : itens) {
            if (item == alvo || (item instanceof Pasta && ((Pasta) item).contem(alvo))) {
                return true;
            }
        }
        return false;
    }
}
