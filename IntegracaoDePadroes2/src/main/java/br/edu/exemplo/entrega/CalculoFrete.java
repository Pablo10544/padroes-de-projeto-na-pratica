package br.edu.exemplo.entrega;

import java.math.BigDecimal;

/** Strategy: contrato dos algoritmos de cálculo de frete. */
public interface CalculoFrete {
    BigDecimal calcular(Pedido pedido);
}
