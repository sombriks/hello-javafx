package hello.examples.dtos;

import com.google.gson.annotations.SerializedName;

public record PokemonSprites(
        String front_default,
        String front_shiny,
        String front_female,
        Other other) {
    public static record Other(
            @SerializedName("official-artwork") PokemonSprites official_artwork
    ) {
    }
}
