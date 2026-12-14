package org.examples;

public class ContratoPF implements IContrato{

    private final ContratoImplementacao implementacao;

    public ContratoPF() {
        this(new ContratoImplementacaoPF());
    }

    public ContratoPF(ContratoImplementacao implementacao) {
        if (implementacao == null) {
            throw new IllegalArgumentException("A implementação do contrato é obrigatória");
        }
        this.implementacao = implementacao;
    }

    @Override
    public String emitir() {
        return this.implementacao.gerarContrato();
    }
}
