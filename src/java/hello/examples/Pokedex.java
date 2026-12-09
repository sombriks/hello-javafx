package hello.examples;

import hello.FxmlComponent;
import hello.examples.dtos.Pokemon;
import hello.examples.services.PokemonService;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;

public class Pokedex extends StackPane implements FxmlComponent {
    private static final double DETAILS_GAP = 8.0;

    public Pokedex() {
        loadTemplate();
    }

    private final PokemonService service = new PokemonService();

    @FXML
    private ListView<Pokemon> pokemonList;

    @FXML
    private StackPane loadingOverlay;

    @FXML
    private BorderPane pokemonContent;

    @FXML
    private StackPane detailsPane;

    @FXML
    private void doSearch() {
        service.next();
    }

    @FXML
    private void initialize() {
        loadingOverlay.visibleProperty().bind(service.runningProperty());
        loadingOverlay.managedProperty().bind(loadingOverlay.visibleProperty());

        service.setOnSucceeded(event ->
                pokemonList.getItems().addAll(service.getValue().pokemons())
        );
        service.restart();
//        pokemonList.itemsProperty().bind(
//                service.valueProperty().map(page ->
//                        page == null
//                                ? FXCollections.<Pokemon>observableArrayList()
//                                : FXCollections.observableArrayList(page.pokemons())
//                )
//        );
    }
}
