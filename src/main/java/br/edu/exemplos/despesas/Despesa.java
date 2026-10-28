package br.edu.exemplos.despesas;

import java.math.BigDecimal;
import java.util.Objects;

public final class Despesa {
    private final BigDecimal valor;

    public Despesa(BigDecimal valor) {
        this.valor = Objects.requireNonNull(valor, "O valor é obrigatório");
        if (valor.signum() <= 0) {
            throw new IllegalArgumentException("O valor deve ser positivo");
        }
    }

    public BigDecimal getValor() {
        return valor;
    }
}
