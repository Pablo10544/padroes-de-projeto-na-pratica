package org.examples;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ContratoPJTest {

    @Test
    void deveEmitirContratoPJ() {
        IContrato contrato = new ContratoPJ();
        assertEquals("Contrato para Pessoa Jur\u00eddica", contrato.emitir());
    }

    @Test
    void deveDelegarEmissaoParaImplementacaoInjetada() {
        ContratoImplementacao implementacao = new ContratoImplementacao() {
            @Override
            public String gerarContrato() {
                return "Contrato PJ personalizado";
            }

            @Override
            public String obterTipo() {
                return "PJ";
            }
        };

        IContrato contrato = new ContratoPJ(implementacao);

        assertEquals("Contrato PJ personalizado", contrato.emitir());
    }

    @Test
    void deveRejeitarImplementacaoNula() {
        assertThrows(IllegalArgumentException.class, () -> new ContratoPJ(null));
    }
}
