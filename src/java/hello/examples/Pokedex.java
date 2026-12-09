package hello.examples;

import hello.FxmlComponent;
import hello.examples.services.PokemonService;
import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;

public class Pokedex extends StackPane implements FxmlComponent {
    public Pokedex() {
        loadTemplate();
    }

    private final PokemonService service = new PokemonService();

    @FXML
    private void initialize() {
        service.restart();
    }
}
