import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BosqueTest {
    @Test
    void reusaTipo() {
        Fabrica fabrica = new Fabrica();

        Tipo a = fabrica.getTipo("Ipe", "Amarelo");
        Tipo b = fabrica.getTipo(new String("Ipe"), new String("Amarelo"));

        assertSame(a, b);
        assertEquals(1, fabrica.getTotal());
        assertEquals("Ipe", a.getNome());
        assertEquals("Amarelo", a.getCor());
    }

    @Test
    void separaTipos() {
        Fabrica fabrica = new Fabrica();

        Tipo a = fabrica.getTipo("Ipe", "Amarelo");
        Tipo b = fabrica.getTipo("Ipe", "Roxo");
        Tipo c = fabrica.getTipo("Acacia", "Amarelo");

        assertNotSame(a, b);
        assertNotSame(a, c);
        assertNotSame(b, c);
        assertEquals(3, fabrica.getTotal());
    }

    @Test
    void evitaColisao() {
        Fabrica fabrica = new Fabrica();

        Tipo a = fabrica.getTipo("A:B", "C");
        Tipo b = fabrica.getTipo("A", "B:C");

        assertNotSame(a, b);
        assertEquals(2, fabrica.getTotal());
    }

    @Test
    void mantemPosicoes() {
        Fabrica fabrica = new Fabrica();
        Bosque bosque = new Bosque(fabrica);

        Arvore a = bosque.plantar(10, 20, "Ipe", "Amarelo");
        Arvore b = bosque.plantar(30, 40, "Ipe", "Amarelo");

        assertNotSame(a, b);
        assertSame(a.getTipo(), b.getTipo());
        assertEquals(10, a.getX());
        assertEquals(20, a.getY());
        assertEquals(30, b.getX());
        assertEquals(40, b.getY());
        assertEquals(2, bosque.getArvores().size());
        assertSame(a, bosque.getArvores().get(0));
        assertSame(b, bosque.getArvores().get(1));
        assertEquals(1, fabrica.getTotal());
    }

    @Test
    void compartilhaEntreBosques() {
        Fabrica fabrica = new Fabrica();
        Bosque a = new Bosque(fabrica);
        Bosque b = new Bosque(fabrica);

        Arvore x = a.plantar(0, 0, "Ipe", "Amarelo");
        Arvore y = b.plantar(1, 1, "Ipe", "Amarelo");

        assertSame(x.getTipo(), y.getTipo());
        assertEquals(1, fabrica.getTotal());
    }

    @Test
    void protegeLista() {
        Bosque bosque = new Bosque(new Fabrica());
        bosque.plantar(0, 0, "Ipe", "Amarelo");

        assertThrows(UnsupportedOperationException.class,
                () -> bosque.getArvores().clear());
        assertEquals(1, bosque.getArvores().size());
    }

    @Test
    void iniciaVazio() {
        Fabrica fabrica = new Fabrica();
        Bosque bosque = new Bosque(fabrica);

        assertEquals(0, fabrica.getTotal());
        assertTrue(bosque.getArvores().isEmpty());
    }

    @Test
    void rejeitaNulos() {
        Fabrica fabrica = new Fabrica();

        assertThrows(NullPointerException.class, () -> fabrica.getTipo(null, "Verde"));
        assertThrows(NullPointerException.class, () -> fabrica.getTipo("Ipe", null));
        assertThrows(NullPointerException.class, () -> new Bosque(null));
        assertThrows(NullPointerException.class, () -> new Arvore(0, 0, null));
        assertEquals(0, fabrica.getTotal());
    }
}
