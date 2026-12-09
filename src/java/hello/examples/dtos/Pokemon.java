package hello.examples.dtos;

public record Pokemon(
        long id,
        String name,
        boolean is_default,
        PokemonResource species,
        PokemonSprites sprites

) {
}
