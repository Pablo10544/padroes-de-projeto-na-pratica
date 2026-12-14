package br.edu.exemplo.entrega;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public abstract class ProcessadorEntrega {
    /** Template Method: fixa a ordem e delega a criação da estratégia à subclasse. */
    public final ResumoEntrega processar(Pedido pedido) {
        validar(pedido);
        CalculoFrete estrategia = criarCalculoFrete();
        BigDecimal frete = estrategia.calcular(pedido).setScale(2, RoundingMode.HALF_UP);
        BigDecimal produtos = pedido.valorProdutos().setScale(2, RoundingMode.HALF_UP);
        return new ResumoEntrega(produtos, frete, produtos.add(frete));
    }

    /** Factory Method: cada criador concreto fornece uma implementação de Strategy. */
    protected abstract CalculoFrete criarCalculoFrete();

    private void validar(Pedido pedido) {
        Objects.requireNonNull(pedido, "Pedido obrigatório");
        Objects.requireNonNull(pedido.pesoKg(), "Peso obrigatório");
        Objects.requireNonNull(pedido.valorProdutos(), "Valor dos produtos obrigatório");
        if (pedido.pesoKg().signum() <= 0) {
            throw new IllegalArgumentException("Peso deve ser maior que zero");
        }
        if (pedido.valorProdutos().signum() < 0) {
            throw new IllegalArgumentException("Valor dos produtos não pode ser negativo");
        }
    }
}
