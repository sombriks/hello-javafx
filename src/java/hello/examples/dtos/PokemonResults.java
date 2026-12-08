package hello.examples.dtos;

public record PokemonResults(long count, String previous, String next, PokemonItem... results) {
}
