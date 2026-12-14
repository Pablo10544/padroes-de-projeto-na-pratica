package org.examples;

public class ContratoImplementacaoPF implements ContratoImplementacao {

    @Override
    public String gerarContrato() {
        return "Contrato para Pessoa F\u00edsica";
    }

    @Override
    public String obterTipo() {
        return "PF";
    }
}
