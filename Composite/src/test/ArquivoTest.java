import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArquivoTest {
    @Test
    void guardaDados() {
        Item item = new Arquivo("foto", 100);

        assertEquals("foto", item.nome());
        assertEquals(100, item.tamanho());
    }

    @Test
    void aceitaZero() {
        assertEquals(0, new Arquivo("vazio", 0).tamanho());
    }

    @Test
    void rejeitaNegativo() {
        assertThrows(IllegalArgumentException.class, () -> new Arquivo("foto", -1));
    }

    @Test
    void rejeitaNomeNulo() {
        assertThrows(NullPointerException.class, () -> new Arquivo(null, 10));
    }
}
