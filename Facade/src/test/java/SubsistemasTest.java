import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class SubsistemasTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 10, 50, 100})
    void aceitarIntensidade(int intensidade) {
        Iluminacao iluminacao = new Iluminacao();

        iluminacao.ajustarIntensidade(intensidade);

        assertEquals(intensidade, iluminacao.getIntensidade());
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 101})
    void rejeitarIntensidade(int intensidade) {
        Iluminacao iluminacao = new Iluminacao();
        iluminacao.ajustarIntensidade(50);

        assertThrows(IllegalArgumentException.class,
                () -> iluminacao.ajustarIntensidade(intensidade));

        assertEquals(50, iluminacao.getIntensidade());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t\n"})
    void rejeitarFilmeInvalido(String filme) {
        Reprodutor reprodutor = new Reprodutor();
        reprodutor.reproduzir("Matrix");

        assertThrows(IllegalArgumentException.class, () -> reprodutor.reproduzir(filme));

        assertTrue(reprodutor.isReproduzindo());
        assertEquals("Matrix", reprodutor.getFilmeAtual());
    }
}
