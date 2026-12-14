package br.edu.exemplo.entrega;

public final class ProcessadorExpresso extends ProcessadorEntrega {
    @Override
    protected CalculoFrete criarCalculoFrete() {
        return new FreteExpresso();
    }
}
