package hello.examples.dtos;

public record Pokemon(
        long id,
        String name,
        boolean is_default,
        PokemonItem species,
        PokemonSprites sprites

) {
}
