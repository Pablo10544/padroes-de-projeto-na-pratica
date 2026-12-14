package main;

public class FabricaRestauranteItaliano implements RestaurantFactoryAbstrata {
    @Override
    public PratoPrincipal criarPratoPrincipal() {
        return new Macarrao();
    }

    @Override
    public Bebida criarBebida() {
        return new Suco();
    }
}
