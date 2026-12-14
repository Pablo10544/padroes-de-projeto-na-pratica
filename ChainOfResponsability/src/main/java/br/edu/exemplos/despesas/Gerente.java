package br.edu.exemplos.despesas;

import java.math.BigDecimal;

public final class Gerente extends Aprovador {
    public Gerente(Aprovador proximo) {
        super(new BigDecimal("5000.00"), proximo);
    }

    @Override
    protected ResultadoAprovacao getResultado() {
        return ResultadoAprovacao.APROVADA_PELO_GERENTE;
    }
}
