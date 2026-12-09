package hello.examples.controls;

import hello.examples.dtos.Pokemon;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class PokemonListCell extends ListCell<Pokemon> {

    private final ImageView sprite = new ImageView();
    private final Label id = new Label();
    private final Label name = new Label();
    private final HBox content = new HBox(12, sprite, new VBox(4, id, name));

    public PokemonListCell() {
        sprite.setFitWidth(64);
        sprite.setFitHeight(64);
        sprite.setPreserveRatio(true);
        content.setAlignment(Pos.CENTER_LEFT);
    }

    @Override
    protected void updateItem(Pokemon pokemon, boolean empty) {
        super.updateItem(pokemon, empty);

        if (empty || pokemon == null) {
            setGraphic(null);
            return;
        }

        id.setText("#" + pokemon.id());
        name.setText(pokemon.name());

        String spriteUrl = pokemon.sprites() == null
                ? null
                : pokemon.sprites().front_default();
        sprite.setImage(spriteUrl == null || spriteUrl.isBlank()
                ? null
                : new Image(spriteUrl, true));

        setGraphic(content);
    }
}
