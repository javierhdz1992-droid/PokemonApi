package tests;

import api.PokemonApi;
import io.qameta.allure.Severity;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class PokemonTest {

    PokemonApi pokemonApi = new PokemonApi();

    @Test
    public void PokemonTest(){
        Response response = pokemonApi.getPokemon("pikachu");

        response.then().statusCode(200);
        System.out.println("Status Code: " + response.getStatusCode());

        List<String> moves = response.jsonPath().getList("moves.move.name");
        //System.out.println("Pikachu's moves: " + moves);
        Assert.assertTrue(moves.contains("thunder"), "Move 'thunder' not found in Pikachu's moves");
    }
}