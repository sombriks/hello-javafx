package hello.examples.client;

import hello.examples.dtos.Pokemon;
import hello.examples.dtos.PokemonSpecies;
import hello.examples.dtos.PokemonResults;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class PokeApiTest {

    @Test
    void shouldListSpecies() {
        PokemonResults pokemonResults = PokeApi.INSTANCE.listSpecies(0,50);
        assertNotNull(pokemonResults);
        assertEquals(50, pokemonResults.results().length);
    }

    @Test
    void shouldGetSpecies() {
        PokemonSpecies species = PokeApi.INSTANCE.getSpecies("psyduck");
        assertNotNull(species);
        assertEquals("psyduck", species.name());
        assertEquals(54, species.id());
    }

    @Test
    void shouldGetPokemon() {
        Pokemon pokwmon = PokeApi.INSTANCE.getPokemon("54");
        assertNotNull(pokwmon);
        assertNotNull(pokwmon.sprites().other().official_artwork().front_default());
    }
}
