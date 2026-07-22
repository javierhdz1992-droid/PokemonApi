package api;

import io.restassured.response.Response;
import utils.BaseApi;

import static io.restassured.RestAssured.given;


public class PokemonApi extends BaseApi {

    private static final String POKEMON_ENDPOINT = "/pokemon/{pokemon}";

    public PokemonApi() {
        super();
    }

    public Response getPokemon(String pokemonName){
        return given()
                .pathParam("pokemon", pokemonName)
                .when()
                .get(POKEMON_ENDPOINT);
    }
}
