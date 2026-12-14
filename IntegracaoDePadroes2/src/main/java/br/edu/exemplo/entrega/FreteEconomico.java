package br.edu.exemplo.entrega;

import java.math.BigDecimal;

public final class FreteEconomico implements CalculoFrete {
    @Override
    public BigDecimal calcular(Pedido pedido) {
        return pedido.pesoKg().multiply(TarifasFrete.getInstancia().tarifaEconomicaPorKg());
    }
}
