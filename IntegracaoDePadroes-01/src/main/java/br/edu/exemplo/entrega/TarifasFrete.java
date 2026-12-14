package br.edu.exemplo.entrega;

import java.math.BigDecimal;

/** Singleton imutável: uma única fonte de tarifas para todas as estratégias. */
public final class TarifasFrete {
    private static final TarifasFrete INSTANCIA = new TarifasFrete();

    private final BigDecimal tarifaEconomicaPorKg = new BigDecimal("5.00");
    private final BigDecimal tarifaExpressaPorKg = new BigDecimal("10.00");
    private final BigDecimal adicionalExpresso = new BigDecimal("15.00");

    private TarifasFrete() {
    }

    public static TarifasFrete getInstancia() {
        return INSTANCIA;
    }

    public BigDecimal tarifaEconomicaPorKg() {
        return tarifaEconomicaPorKg;
    }

    public BigDecimal tarifaExpressaPorKg() {
        return tarifaExpressaPorKg;
    }

    public BigDecimal adicionalExpresso() {
        return adicionalExpresso;
    }
}
