import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class InterpretadorTest {

    private static final double DELTA = 0.000001;

    @ParameterizedTest
    @CsvSource({
        "42, 42",
        "0, 0",
        "2 + 3, 5",
        "2 - 5, -3",
        "2.5 * 4, 10",
        "7 / 2, 3.5",
        "2 + 3 * 4, 20",
        "10 - 2 * 3 / 4 + 1, 7",
        "0.1 + 0.2, 0.3",
        "2 - 5 * 2, -6"
    })
    void interpreta(String expressao, double esperado) {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);

        assertEquals(esperado, interpretador.interpretar(), DELTA);
    }

    @ParameterizedTest
    @ValueSource(strings = {"2 +", "2 -", "2 *", "2 /", "2 ^ 3", "abc"})
    void rejeita(String expressao) {
        assertThrows(IllegalArgumentException.class,
            () -> new InterpretadorExpressoesAritmeticas(expressao));
    }

    @Test
    void repete() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("5 + 3");

        assertEquals(8, interpretador.interpretar(), DELTA);
        assertEquals(8, interpretador.interpretar(), DELTA);
    }
}
