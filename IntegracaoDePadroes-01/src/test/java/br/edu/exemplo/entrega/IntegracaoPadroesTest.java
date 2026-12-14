package br.edu.exemplo.entrega;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.*;

class IntegracaoPadroesTest {
    @Test
    void integraOsQuatroPadroesNaEntregaEconomica() {
        ResumoEntrega resumo = new ProcessadorEconomico().processar(pedido("2", "100.00"));

        assertAll(
                () -> assertEquals(new BigDecimal("100.00"), resumo.valorProdutos()),
                () -> assertEquals(new BigDecimal("10.00"), resumo.frete()),
                () -> assertEquals(new BigDecimal("110.00"), resumo.total())
        );
    }

    @Test
    void integraOsQuatroPadroesNaEntregaExpressa() {
        ResumoEntrega resumo = new ProcessadorExpresso().processar(pedido("2", "100.00"));

        assertAll(
                () -> assertEquals(new BigDecimal("35.00"), resumo.frete()),
                () -> assertEquals(new BigDecimal("135.00"), resumo.total())
        );
    }

    @Test
    void factoryMethodsCriamAsEstrategiasCorrespondentes() {
        assertAll(
                () -> assertInstanceOf(FreteEconomico.class,
                        new ProcessadorEconomico().criarCalculoFrete()),
                () -> assertInstanceOf(FreteExpresso.class,
                        new ProcessadorExpresso().criarCalculoFrete())
        );
    }

    @Test
    void singletonSempreRetornaAMesmaInstancia() {
        assertSame(TarifasFrete.getInstancia(), TarifasFrete.getInstancia());
    }

    @Test
    void permiteOutraEstrategiaSemAlterarOTemplate() {
        ProcessadorEntrega processador = new ProcessadorEntrega() {
            @Override
            protected CalculoFrete criarCalculoFrete() {
                return pedido -> BigDecimal.ZERO;
            }
        };

        ResumoEntrega resumo = processador.processar(pedido("2", "100.00"));

        assertEquals(new BigDecimal("0.00"), resumo.frete());
        assertEquals(new BigDecimal("100.00"), resumo.total());
    }

    @Test
    void templateValidaAntesDeCriarAEstrategia() {
        AtomicBoolean fabricaExecutada = new AtomicBoolean();
        ProcessadorEntrega processador = new ProcessadorEntrega() {
            @Override
            protected CalculoFrete criarCalculoFrete() {
                fabricaExecutada.set(true);
                return new FreteEconomico();
            }
        };

        assertThrows(IllegalArgumentException.class,
                () -> processador.processar(pedido("0", "100.00")));
        assertFalse(fabricaExecutada.get());
    }

    @ParameterizedTest
    @CsvSource({"0, 100", "-1, 100", "2, -0.01"})
    void rejeitaPesoNaoPositivoOuValorNegativo(String peso, String valor) {
        assertThrows(IllegalArgumentException.class,
                () -> new ProcessadorEconomico().processar(pedido(peso, valor)));
    }

    @Test
    void rejeitaPedidoECamposNulos() {
        ProcessadorEntrega processador = new ProcessadorExpresso();
        assertAll(
                () -> assertThrows(NullPointerException.class, () -> processador.processar(null)),
                () -> assertThrows(NullPointerException.class,
                        () -> processador.processar(new Pedido(null, BigDecimal.TEN))),
                () -> assertThrows(NullPointerException.class,
                        () -> processador.processar(new Pedido(BigDecimal.ONE, null)))
        );
    }

    @Test
    void aceitaValorDosProdutosIgualAZero() {
        ResumoEntrega resumo = new ProcessadorEconomico().processar(pedido("1", "0"));
        assertEquals(new BigDecimal("5.00"), resumo.total());
    }

    @Test
    void arredondaFreteEProdutosParaCentavosComHalfUp() {
        ResumoEntrega resumo = new ProcessadorEconomico().processar(pedido("0.333", "10.005"));
        assertAll(
                () -> assertEquals(new BigDecimal("1.67"), resumo.frete()),
                () -> assertEquals(new BigDecimal("10.01"), resumo.valorProdutos()),
                () -> assertEquals(new BigDecimal("11.68"), resumo.total())
        );
    }

    private Pedido pedido(String peso, String valor) {
        return new Pedido(new BigDecimal(peso), new BigDecimal(valor));
    }
}
