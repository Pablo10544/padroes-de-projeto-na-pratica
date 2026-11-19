import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class CinemaFacadeTest {
    private Projetor projetor;
    private Reprodutor reprodutor;
    private Iluminacao iluminacao;
    private CinemaFacade cinema;

    @BeforeEach
    void prepararCinema() {
        projetor = new Projetor();
        reprodutor = new Reprodutor();
        iluminacao = new Iluminacao();
        cinema = new CinemaFacade(projetor, reprodutor, iluminacao);
    }

    @Test
    void iniciarSessao() {
        cinema.assistirFilme("Interestelar");

        assertTrue(projetor.isLigado());
        assertTrue(reprodutor.isReproduzindo());
        assertEquals("Interestelar", reprodutor.getFilmeAtual());
        assertEquals(10, iluminacao.getIntensidade());
    }

    @Test
    void encerrarSessao() {
        cinema.assistirFilme("Interestelar");
        cinema.encerrarSessao();

        verificarCinemaEncerrado();
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t\n"})
    void rejeitarFilmeInvalido(String filme) {
        assertThrows(IllegalArgumentException.class, () -> cinema.assistirFilme(filme));

        verificarCinemaEncerrado();
    }

    @Test
    void preservarSessao() {
        cinema.assistirFilme("Interestelar");

        assertThrows(IllegalArgumentException.class, () -> cinema.assistirFilme(" "));

        assertTrue(projetor.isLigado());
        assertEquals("Interestelar", reprodutor.getFilmeAtual());
        assertEquals(10, iluminacao.getIntensidade());
    }

    @Test
    void encerrarSemSessao() {
        cinema.encerrarSessao();
        cinema.encerrarSessao();

        verificarCinemaEncerrado();
    }

    @Test
    void reiniciarSessao() {
        cinema.assistirFilme("Interestelar");
        cinema.encerrarSessao();
        cinema.assistirFilme("Matrix");

        assertTrue(projetor.isLigado());
        assertEquals("Matrix", reprodutor.getFilmeAtual());
        assertEquals(10, iluminacao.getIntensidade());
    }

    @Test
    void rejeitarDependenciasNulas() {
        assertThrows(NullPointerException.class,
                () -> new CinemaFacade(null, reprodutor, iluminacao));
        assertThrows(NullPointerException.class,
                () -> new CinemaFacade(projetor, null, iluminacao));
        assertThrows(NullPointerException.class,
                () -> new CinemaFacade(projetor, reprodutor, null));
    }

    @Test
    void usarCinemaPadrao() {
        CinemaFacade cinemaPadrao = new CinemaFacade();

        assertDoesNotThrow(() -> {
            cinemaPadrao.assistirFilme("Interestelar");
            cinemaPadrao.encerrarSessao();
        });
    }

    private void verificarCinemaEncerrado() {
        assertFalse(projetor.isLigado());
        assertFalse(reprodutor.isReproduzindo());
        assertNull(reprodutor.getFilmeAtual());
        assertEquals(100, iluminacao.getIntensidade());
    }
}
