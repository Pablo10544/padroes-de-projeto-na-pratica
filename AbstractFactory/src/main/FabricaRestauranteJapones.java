package main;

public class FabricaRestauranteJapones implements RestaurantFactoryAbstrata {
    @Override
    public PratoPrincipal criarPratoPrincipal() {
        return new Sushi();
    }

    @Override
    public Bebida criarBebida() {
        return new Refrigerante();
    }
}
