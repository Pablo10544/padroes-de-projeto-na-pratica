package br.edu.exemplos.despesas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class AprovadorTest {
    private Aprovador cadeia;

    @BeforeEach
    void montarCadeia() {
        cadeia = new Supervisor(new Gerente(new Diretor(null)));
    }

    @ParameterizedTest
    @CsvSource({
            "0.01, APROVADA_PELO_SUPERVISOR",
            "500.00, APROVADA_PELO_SUPERVISOR",
            "1000.00, APROVADA_PELO_SUPERVISOR",
            "1000.01, APROVADA_PELO_GERENTE",
            "5000.00, APROVADA_PELO_GERENTE",
            "5000.01, APROVADA_PELO_DIRETOR",
            "20000.00, APROVADA_PELO_DIRETOR",
            "20000.01, NAO_APROVADA"
    })
    void deveEncaminharAteOResponsavelComLimiteSuficiente(
            String valor, ResultadoAprovacao esperado) {
        assertEquals(esperado, cadeia.aprovar(new Despesa(new BigDecimal(valor))));
    }

    @Test
    void deveEncerrarACadeiaAssimQueADespesaForAprovada() {
        Aprovador proximo = new Aprovador(new BigDecimal("20000"), null) {
            @Override
            protected ResultadoAprovacao getResultado() {
                return fail("O próximo aprovador não deveria ser consultado");
            }
        };
        Aprovador supervisor = new Supervisor(proximo);

        assertEquals(ResultadoAprovacao.APROVADA_PELO_SUPERVISOR,
                supervisor.aprovar(new Despesa(new BigDecimal("1000"))));
    }

    @Test
    void deveRetornarNaoAprovadaQuandoNaoHouverProximoResponsavel() {
        assertEquals(ResultadoAprovacao.NAO_APROVADA,
                new Supervisor(null).aprovar(new Despesa(new BigDecimal("1000.01"))));
    }

    @Test
    void devePermitirComporUmaCadeiaComOutrosResponsaveis() {
        Aprovador cadeiaReduzida = new Supervisor(new Diretor(null));

        assertEquals(ResultadoAprovacao.APROVADA_PELO_DIRETOR,
                cadeiaReduzida.aprovar(new Despesa(new BigDecimal("1500"))));
    }

    @Test
    void deveRejeitarDespesaNula() {
        assertThrows(NullPointerException.class, () -> cadeia.aprovar(null));
    }

    @ParameterizedTest
    @CsvSource({"0", "-0.01", "-1000"})
    void deveRejeitarValorNaoPositivo(String valor) {
        assertThrows(IllegalArgumentException.class,
                () -> new Despesa(new BigDecimal(valor)));
    }

    @Test
    void deveRejeitarValorNulo() {
        assertThrows(NullPointerException.class, () -> new Despesa(null));
    }
}
