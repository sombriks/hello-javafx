package hello.examples.controls;

import hello.examples.dtos.Pokemon;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class PokemonDetails extends StackPane {
    public PokemonDetails(Pokemon pokemon) {
        Label id = new Label("#" + pokemon.id());
        ImageView artwork = new ImageView();
        artwork.setFitWidth(240);
        artwork.setFitHeight(240);
        artwork.setPreserveRatio(true);

        String artworkUrl = null;
        if (pokemon.sprites() != null
                && pokemon.sprites().other() != null
                && pokemon.sprites().other().official_artwork() != null) {
            artworkUrl = pokemon.sprites().other().official_artwork().front_default();
        }
        if (artworkUrl != null && !artworkUrl.isBlank()) {
            artwork.setImage(new Image(artworkUrl, true));
        }

        Label name = new Label(pokemon.name());
        VBox details = new VBox(10, id, artwork, name);
        details.setAlignment(Pos.TOP_CENTER);

        setAlignment(Pos.TOP_CENTER);
        getChildren().add(details);
    }
}
