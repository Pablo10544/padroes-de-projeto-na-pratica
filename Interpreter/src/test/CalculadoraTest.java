import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculadoraTest {

    private static final double DELTA = 0.000001;

    @ParameterizedTest
    @CsvSource({
        "2 + 3, 5",
        "8 - 3, 5",
        "2 * 3, 6",
        "9 / 2, 4.5",
        "10 - 2 * 3 / 4 + 1, 7"
    })
    void calcula(String expressao, double esperado) {
        Calculadora calculadora = new Calculadora(expressao);

        assertEquals(esperado, calculadora.calcular(), DELTA);
    }

    @Test
    void rejeita() {
        assertThrows(IllegalArgumentException.class, () -> new Calculadora("2 +"));
    }

    @Test
    void repete() {
        Calculadora calculadora = new Calculadora("2 + 3");

        assertEquals(5, calculadora.calcular(), DELTA);
        assertEquals(5, calculadora.calcular(), DELTA);
    }
}
