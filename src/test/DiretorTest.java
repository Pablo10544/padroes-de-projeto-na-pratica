import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiretorTest {
    @Test
    void criaCasaCompleta() {
        Casa casa = new Diretor(new Builder()).completa();

        assertEquals(4, casa.getQuartos());
        assertTrue(casa.temGaragem());
        assertTrue(casa.temPiscina());
    }

    @Test
    void criaCasaSimplesDepoisDaCompleta() {
        Diretor diretor = new Diretor(new Builder());
        Casa completa = diretor.completa();
        Casa simples = diretor.simples();

        assertEquals(2, simples.getQuartos());
        assertFalse(simples.temGaragem());
        assertFalse(simples.temPiscina());
        assertEquals(4, completa.getQuartos());
        assertTrue(completa.temGaragem());
        assertTrue(completa.temPiscina());
    }

    @Test
    void rejeitaBuilderNulo() {
        assertThrows(NullPointerException.class, () -> new Diretor(null));
    }
}
