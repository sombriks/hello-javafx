package hello.examples.client;

import hello.examples.dtos.Pokemon;
import hello.examples.dtos.PokemonSpecies;
import hello.examples.dtos.PokemonResults;
import kong.unirest.Unirest;

import java.util.Map;

public enum PokeApi {
    INSTANCE;

    PokeApi() {
        Unirest.config().defaultBaseUrl("https://pokeapi.co/api/v2");
    }

    public PokemonResults listSpecies(long offset, long limit) {
        return Unirest.get("/pokemon-species")
                .queryString(Map.of("limit", limit, "offset", offset))
                .asObject(PokemonResults.class)
                .getBody();
    }

    public PokemonSpecies getSpecies(String nameOrId) {
        return Unirest.get("/pokemon-species/{nameOrId}")
                .routeParam("nameOrId", nameOrId)
                .asObject(PokemonSpecies.class)
                .getBody();
    }

    public Pokemon getPokemon(String nameOrId) {
        return Unirest.get("/pokemon/{nameOrId}")
                .routeParam("nameOrId", nameOrId)
                .asObject(Pokemon.class)
                .getBody();
    }
}
