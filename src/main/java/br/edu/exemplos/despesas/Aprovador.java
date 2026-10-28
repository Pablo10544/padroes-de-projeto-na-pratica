package br.edu.exemplos.despesas;

import java.math.BigDecimal;
import java.util.Objects;

public abstract class Aprovador {
    private final BigDecimal limite;
    private final Aprovador proximo;

    protected Aprovador(BigDecimal limite, Aprovador proximo) {
        this.limite = Objects.requireNonNull(limite, "O limite é obrigatório");
        if (limite.signum() <= 0) {
            throw new IllegalArgumentException("O limite deve ser positivo");
        }
        this.proximo = proximo;
    }

    public final ResultadoAprovacao aprovar(Despesa despesa) {
        Objects.requireNonNull(despesa, "A despesa é obrigatória");
        if (despesa.getValor().compareTo(limite) <= 0) {
            return getResultado();
        }
        return proximo == null
                ? ResultadoAprovacao.NAO_APROVADA
                : proximo.aprovar(despesa);
    }

    protected abstract ResultadoAprovacao getResultado();
}
