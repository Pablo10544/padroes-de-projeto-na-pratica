package test;

import main.FabricaRestauranteItaliano;
import main.FabricaRestauranteJapones;
import main.RestaurantFactoryAbstrata;
import main.Restaurante;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RestauranteTest {
    @Test
    void deveComerSushi(){
        RestaurantFactoryAbstrata fabrica = new FabricaRestauranteJapones();
        Restaurante restaurante = new Restaurante(fabrica);
        assertEquals(restaurante.comerPratoPrincipal(),"sushi comido");
    }
    @Test
    void deveBeberRefrigerante(){
        RestaurantFactoryAbstrata fabrica = new FabricaRestauranteJapones();
        Restaurante restaurante = new Restaurante(fabrica);
        assertEquals(restaurante.beberBebida(),"refrigerante bebido");
    }
    @Test
    void deveComerMacarrao(){
        RestaurantFactoryAbstrata fabrica = new FabricaRestauranteItaliano();
        Restaurante restaurante = new Restaurante(fabrica);
        assertEquals(restaurante.comerPratoPrincipal(),"macarrao comido");
    }
    @Test
    void deveBeberSuco(){
        RestaurantFactoryAbstrata fabrica = new FabricaRestauranteItaliano();
        Restaurante restaurante = new Restaurante(fabrica);
        assertEquals(restaurante.beberBebida(),"suco bebido");
    }
}
