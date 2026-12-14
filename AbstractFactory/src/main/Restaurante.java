package main;

public class Restaurante {
    private PratoPrincipal pratoPrincipal;
    private Bebida bebida;
    public Restaurante(RestaurantFactoryAbstrata factory){
        pratoPrincipal = factory.criarPratoPrincipal();
                bebida = factory.criarBebida();
    }
    public String comerPratoPrincipal(){
        return this.pratoPrincipal.comer();
    }
    public String beberBebida(){
        return this.bebida.beber();
    }
}
