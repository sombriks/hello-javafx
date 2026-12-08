package hello.examples.dtos;

public record PokemonSpecies(long id, String name, PokemonVariety... varieties) {
}
