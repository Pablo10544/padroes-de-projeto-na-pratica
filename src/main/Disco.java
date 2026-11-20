import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public class Disco implements Arquivo {
    private final Path caminho;

    public Disco(Path caminho) {
        this.caminho = Objects.requireNonNull(caminho);
    }

    @Override
    public byte[] ler() throws IOException {
        return Files.readAllBytes(caminho);
    }
}
