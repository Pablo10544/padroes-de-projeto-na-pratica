import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OperacoesTest {

    private static final double DELTA = 0.000001;

    @Test
    void numero() {
        Numero numero = new Numero(2.5);

        assertEquals(2.5, numero.getNumero(), DELTA);
        assertEquals(2.5, numero.interpretar(), DELTA);
    }

    @Test
    void soma() {
        Adicao soma = new Adicao(new Numero(2.5), new Numero(3));

        assertEquals(5.5, soma.interpretar(), DELTA);
    }

    @Test
    void subtracao() {
        Subtracao subtracao = new Subtracao(new Numero(2), new Numero(5));

        assertEquals(-3, subtracao.interpretar(), DELTA);
    }

    @Test
    void multiplicacao() {
        Multiplicacao multiplicacao = new Multiplicacao(new Numero(2.5), new Numero(4));

        assertEquals(10, multiplicacao.interpretar(), DELTA);
    }

    @Test
    void divisao() {
        Divisao divisao = new Divisao(new Numero(7), new Numero(2));

        assertEquals(3.5, divisao.interpretar(), DELTA);
    }
}
