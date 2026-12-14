package br.edu.exemplo.entrega;

public final class ProcessadorEconomico extends ProcessadorEntrega {
    @Override
    protected CalculoFrete criarCalculoFrete() {
        return new FreteEconomico();
    }
}
