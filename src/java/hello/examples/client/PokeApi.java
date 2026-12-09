package hello.examples.client;

import hello.examples.dtos.Pokemon;
import hello.examples.dtos.PokemonPage;
import hello.examples.dtos.PokemonResults;
import hello.examples.dtos.PokemonSpecies;
import kong.unirest.Unirest;

import java.util.Arrays;
import java.util.List;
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

    public PokemonPage listPokemons(long offset, long limit) {
        PokemonResults results =  Unirest.get("/pokemon")
                .queryString(Map.of("limit", limit, "offset", offset))
                .asObject(PokemonResults.class)
                .getBody();
            List<Pokemon> pokemons =  Arrays.stream(results.results()).map(result -> {
                String name = result.name();
                return getPokemon(name);
            }).toList();
        long count = results.count();
        boolean hasPrevious = results.previous() != null;
        boolean hasNext = results.next() != null;
        return new PokemonPage(count, limit, offset, hasPrevious, hasNext, pokemons);
    }

    public Pokemon getPokemon(String nameOrId) {
        return Unirest.get("/pokemon/{nameOrId}")
                .routeParam("nameOrId", nameOrId)
                .asObject(Pokemon.class)
                .getBody();
    }
}
