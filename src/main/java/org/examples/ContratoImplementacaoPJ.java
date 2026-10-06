package org.examples;

public class ContratoImplementacaoPJ implements ContratoImplementacao {

    @Override
    public String gerarContrato() {
        return "Contrato para Pessoa Jur\u00eddica";
    }

    @Override
    public String obterTipo() {
        return "PJ";
    }
}
