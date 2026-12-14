package br.edu.exemplos.despesas;

import java.math.BigDecimal;

public final class Supervisor extends Aprovador {
    public Supervisor(Aprovador proximo) {
        super(new BigDecimal("1000.00"), proximo);
    }

    @Override
    protected ResultadoAprovacao getResultado() {
        return ResultadoAprovacao.APROVADA_PELO_SUPERVISOR;
    }
}
