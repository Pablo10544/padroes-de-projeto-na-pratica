package br.edu.exemplo.entrega;

import java.math.BigDecimal;

public final class FreteExpresso implements CalculoFrete {
    @Override
    public BigDecimal calcular(Pedido pedido) {
        TarifasFrete tarifas = TarifasFrete.getInstancia();
        return pedido.pesoKg().multiply(tarifas.tarifaExpressaPorKg())
                .add(tarifas.adicionalExpresso());
    }
}
