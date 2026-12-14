package br.edu.exemplo.entrega;

import java.math.BigDecimal;

/** Peso em quilogramas e valor dos produtos em reais. */
public record Pedido(BigDecimal pesoKg, BigDecimal valorProdutos) {
}
