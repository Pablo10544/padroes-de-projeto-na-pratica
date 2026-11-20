import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ArquivoTest {
    @TempDir
    Path pasta;

    @Test
    void discoLeArquivo() throws IOException {
        Path caminho = pasta.resolve("dados.txt");
        byte[] dados = {1, 2, 3};
        Files.write(caminho, dados);
        Arquivo arquivo = new Disco(caminho);

        assertArrayEquals(dados, arquivo.ler());
    }

    @Test
    void proxyAdiaLeitura() throws IOException {
        Path caminho = pasta.resolve("dados.txt");
        Arquivo arquivo = assertDoesNotThrow(() -> new Proxy(caminho));
        byte[] dados = {4, 5};
        Files.write(caminho, dados);

        assertArrayEquals(dados, arquivo.ler());
    }

    @Test
    void proxyUsaCache() throws IOException {
        Path caminho = pasta.resolve("dados.txt");
        byte[] dados = {1, 2};
        Files.write(caminho, dados);
        Arquivo arquivo = new Proxy(caminho);
        assertArrayEquals(dados, arquivo.ler());

        Files.delete(caminho);

        assertArrayEquals(dados, arquivo.ler());
    }

    @Test
    void proxyProtegeCache() throws IOException {
        Path caminho = pasta.resolve("dados.txt");
        Files.write(caminho, new byte[]{1, 2});
        Arquivo arquivo = new Proxy(caminho);

        byte[] copia = arquivo.ler();
        copia[0] = 9;

        assertArrayEquals(new byte[]{1, 2}, arquivo.ler());
    }

    @Test
    void proxyPermiteNovaTentativa() throws IOException {
        Path caminho = pasta.resolve("dados.txt");
        Arquivo arquivo = new Proxy(caminho);
        assertThrows(IOException.class, arquivo::ler);

        byte[] dados = {7};
        Files.write(caminho, dados);

        assertArrayEquals(dados, arquivo.ler());
    }
}
