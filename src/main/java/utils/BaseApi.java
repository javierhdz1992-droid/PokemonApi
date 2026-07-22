package utils;

import io.restassured.RestAssured;

public class BaseApi {

    protected BaseApi() {
        RestAssured.baseURI = "https://pokeapi.co/api/v2";
    }
}
