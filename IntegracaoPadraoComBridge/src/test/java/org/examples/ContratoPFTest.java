package org.examples;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ContratoPFTest {

    @Test
    void deveEmitirContratoPF() {
        IContrato contrato = new ContratoPF();
        assertEquals("Contrato para Pessoa F\u00edsica", contrato.emitir());
    }

    @Test
    void deveDelegarEmissaoParaImplementacaoInjetada() {
        ContratoImplementacao implementacao = new ContratoImplementacao() {
            @Override
            public String gerarContrato() {
                return "Contrato PF personalizado";
            }

            @Override
            public String obterTipo() {
                return "PF";
            }
        };

        IContrato contrato = new ContratoPF(implementacao);

        assertEquals("Contrato PF personalizado", contrato.emitir());
    }

    @Test
    void deveRejeitarImplementacaoNula() {
        assertThrows(IllegalArgumentException.class, () -> new ContratoPF(null));
    }
}
