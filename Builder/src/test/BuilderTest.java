import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BuilderTest {
    @Test
    void criaCasaPadrao() {
        Casa casa = new Builder().build();

        assertEquals(1, casa.getQuartos());
        assertFalse(casa.temGaragem());
        assertFalse(casa.temPiscina());
    }

    @Test
    void criaCasaPersonalizada() {
        Casa casa = new Builder().quartos(3).garagem(true).piscina(true).build();

        assertEquals(3, casa.getQuartos());
        assertTrue(casa.temGaragem());
        assertTrue(casa.temPiscina());
    }

    @Test
    void rejeitaQuartosInvalidos() {
        Builder builder = new Builder();

        assertThrows(IllegalArgumentException.class, () -> builder.quartos(0));
        assertThrows(IllegalArgumentException.class, () -> builder.quartos(-1));
    }

    @Test
    void preservaCasasAnteriores() {
        Builder builder = new Builder().quartos(2);
        Casa primeira = builder.build();
        Casa segunda = builder.quartos(4).garagem(true).piscina(true).build();

        assertNotSame(primeira, segunda);
        assertEquals(2, primeira.getQuartos());
        assertFalse(primeira.temGaragem());
        assertFalse(primeira.temPiscina());
        assertEquals(4, segunda.getQuartos());
        assertTrue(segunda.temGaragem());
        assertTrue(segunda.temPiscina());
    }

    @Test
    void criaInstanciasDistintas() {
        Builder builder = new Builder();

        assertNotSame(builder.build(), builder.build());
    }
}
