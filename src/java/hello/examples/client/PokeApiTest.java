package hello.examples.client;

import hello.examples.dtos.Pokemon;
import hello.examples.dtos.PokemonPage;
import hello.examples.dtos.PokemonSpecies;
import hello.examples.dtos.PokemonResults;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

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

    @Test
    void shouldListPokemons() {
        PokemonPage firstPage = PokeApi.INSTANCE.listPokemons(0, 5);
        assertNotNull(firstPage);
        assertEquals(0, firstPage.offset());
        assertEquals(5, firstPage.limit());
        assertTrue(firstPage.count() > 5);
        assertFalse(firstPage.hasPrevious());
        assertTrue(firstPage.hasNext());
        assertEquals(5, firstPage.pokemons().size());
        assertEquals("bulbasaur", firstPage.pokemons().getFirst().name());

        PokemonPage secondPage = PokeApi.INSTANCE.listPokemons(5, 5);
        assertNotNull(secondPage);
        assertEquals(5, secondPage.offset());
        assertEquals(5, secondPage.limit());
        assertTrue(secondPage.hasPrevious());
        assertTrue(secondPage.hasNext());
        assertEquals(5, secondPage.pokemons().size());
        assertEquals("charizard", secondPage.pokemons().getFirst().name());
    }
}
