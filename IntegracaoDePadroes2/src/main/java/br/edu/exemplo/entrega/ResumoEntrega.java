package br.edu.exemplo.entrega;

import java.math.BigDecimal;

public record ResumoEntrega(BigDecimal valorProdutos, BigDecimal frete, BigDecimal total) {
}
