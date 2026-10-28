package br.edu.exemplos.despesas;

import java.math.BigDecimal;

public final class Diretor extends Aprovador {
    public Diretor(Aprovador proximo) {
        super(new BigDecimal("20000.00"), proximo);
    }

    @Override
    protected ResultadoAprovacao getResultado() {
        return ResultadoAprovacao.APROVADA_PELO_DIRETOR;
    }
}
