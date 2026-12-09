package hello.examples.dtos;

import java.util.List;

public record PokemonPage(
        long count,
        long limit,
        long offset,
        boolean hasPrevious,
        boolean hasNext,
        List<Pokemon> pokemons) {
}
