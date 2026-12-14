import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DocTest {
    @Test
    void copiaPreservaDados() {
        Doc origem = new Doc("Relatorio");
        origem.adicionar("Inicio");
        origem.adicionar("Fim");

        Doc copia = origem.copiar();

        assertNotSame(origem, copia);
        assertEquals("Relatorio", copia.getTitulo());
        assertEquals(2, copia.getPartes().size());
        assertEquals("Inicio", copia.getPartes().get(0).getTexto());
        assertEquals("Fim", copia.getPartes().get(1).getTexto());
        assertNotSame(origem.getPartes().get(0), copia.getPartes().get(0));
        assertNotSame(origem.getPartes().get(1), copia.getPartes().get(1));
    }

    @Test
    void alterarCopiaPreservaOrigem() {
        Doc origem = new Doc("Modelo");
        origem.adicionar("Texto original");
        Doc copia = origem.copiar();

        copia.setTitulo("Copia");
        copia.getPartes().get(0).setTexto("Texto alterado");
        copia.adicionar("Nova parte");

        assertEquals("Modelo", origem.getTitulo());
        assertEquals("Texto original", origem.getPartes().get(0).getTexto());
        assertEquals(1, origem.getPartes().size());
        assertEquals("Copia", copia.getTitulo());
        assertEquals("Texto alterado", copia.getPartes().get(0).getTexto());
        assertEquals(2, copia.getPartes().size());
    }

    @Test
    void alterarOrigemPreservaCopia() {
        Doc origem = new Doc("Modelo");
        origem.adicionar("Inicio");
        Doc copia = origem.copiar();

        origem.setTitulo("Outro titulo");
        origem.getPartes().get(0).setTexto("Outro texto");
        origem.adicionar("Fim");

        assertEquals("Modelo", copia.getTitulo());
        assertEquals("Inicio", copia.getPartes().get(0).getTexto());
        assertEquals(1, copia.getPartes().size());
    }

    @Test
    void copiaDocumentoVazioPelaInterface() {
        Proto origem = new Doc("Vazio");

        Doc copia = assertInstanceOf(Doc.class, origem.copiar());

        assertNotSame(origem, copia);
        assertEquals("Vazio", copia.getTitulo());
        assertTrue(copia.getPartes().isEmpty());
    }
}
