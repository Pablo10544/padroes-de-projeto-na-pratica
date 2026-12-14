package org.examples;

public class ContratoPJ implements IContrato{

    private final ContratoImplementacao implementacao;

    public ContratoPJ() {
        this(new ContratoImplementacaoPJ());
    }

    public ContratoPJ(ContratoImplementacao implementacao) {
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
