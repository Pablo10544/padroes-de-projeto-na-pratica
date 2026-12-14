import java.io.IOException;
import java.nio.file.Path;
import java.util.Objects;

public class Proxy implements Arquivo {
    private final Path caminho;
    private Disco disco;
    private byte[] dados;

    public Proxy(Path caminho) {
        this.caminho = Objects.requireNonNull(caminho);
    }

    @Override
    public byte[] ler() throws IOException {
        if (disco == null) {
            disco = new Disco(caminho);
        }
        if (dados == null) {
            dados = disco.ler();
        }
        return dados.clone();
    }
}
