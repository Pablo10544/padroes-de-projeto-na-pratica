import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PastaTest {
    @Test
    void iniciaVazia() {
        Pasta pasta = new Pasta("docs");

        assertEquals("docs", pasta.nome());
        assertEquals(0, pasta.tamanho());
        assertTrue(pasta.itens().isEmpty());
    }

    @Test
    void somaArvore() {
        Pasta raiz = new Pasta("raiz");
        Pasta docs = new Pasta("docs");
        Pasta fotos = new Pasta("fotos");
        fotos.adicionar(new Arquivo("foto", 30));
        docs.adicionar(new Arquivo("texto", 20));
        docs.adicionar(fotos);
        raiz.adicionar(new Arquivo("nota", 10));
        raiz.adicionar(docs);

        Item item = raiz;
        assertEquals(60, item.tamanho());
    }

    @Test
    void refleteMudancas() {
        Pasta raiz = new Pasta("raiz");
        Pasta docs = new Pasta("docs");
        Arquivo texto = new Arquivo("texto", 20);
        raiz.adicionar(docs);
        docs.adicionar(texto);

        assertEquals(20, raiz.tamanho());
        assertTrue(docs.remover(texto));
        assertEquals(0, raiz.tamanho());
        assertFalse(docs.remover(texto));
    }

    @Test
    void removePasta() {
        Pasta raiz = new Pasta("raiz");
        Pasta docs = new Pasta("docs");
        docs.adicionar(new Arquivo("texto", 20));
        raiz.adicionar(docs);

        assertTrue(raiz.remover(docs));
        assertEquals(0, raiz.tamanho());
        assertTrue(raiz.itens().isEmpty());
    }

    @Test
    void protegeItens() {
        Pasta pasta = new Pasta("docs");
        Arquivo texto = new Arquivo("texto", 20);
        pasta.adicionar(texto);

        assertEquals(texto, pasta.itens().get(0));
        assertThrows(UnsupportedOperationException.class, () -> pasta.itens().clear());
        assertEquals(20, pasta.tamanho());
    }

    @Test
    void rejeitaNulos() {
        assertThrows(NullPointerException.class, () -> new Pasta(null));
        Pasta pasta = new Pasta("docs");
        assertThrows(NullPointerException.class, () -> pasta.adicionar(null));
    }

    @Test
    void rejeitaCicloDireto() {
        Pasta pasta = new Pasta("docs");

        assertThrows(IllegalArgumentException.class, () -> pasta.adicionar(pasta));
        assertTrue(pasta.itens().isEmpty());
    }

    @Test
    void rejeitaCicloIndireto() {
        Pasta raiz = new Pasta("raiz");
        Pasta docs = new Pasta("docs");
        Pasta fotos = new Pasta("fotos");
        raiz.adicionar(docs);
        docs.adicionar(fotos);

        assertThrows(IllegalArgumentException.class, () -> fotos.adicionar(raiz));
        assertEquals(0, raiz.tamanho());
    }

    @Test
    void rejeitaOverflow() {
        Pasta pasta = new Pasta("docs");
        pasta.adicionar(new Arquivo("a", Long.MAX_VALUE));
        pasta.adicionar(new Arquivo("b", 1));

        assertThrows(ArithmeticException.class, pasta::tamanho);
    }
}
