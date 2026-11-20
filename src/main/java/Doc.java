import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Doc implements Proto {
    private String titulo;
    private final List<Parte> partes = new ArrayList<>();

    public Doc(String titulo) {
        this.titulo = titulo;
    }

    private Doc(Doc origem) {
        this.titulo = origem.titulo;
        for (Parte parte : origem.partes) {
            partes.add(new Parte(parte.getTexto()));
        }
    }

    @Override
    public Doc copiar() {
        return new Doc(this);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void adicionar(String texto) {
        partes.add(new Parte(texto));
    }

    public List<Parte> getPartes() {
        return Collections.unmodifiableList(partes);
    }
}
