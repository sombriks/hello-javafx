package hello.examples;

import hello.FxmlComponent;
import hello.examples.controls.PokemonDetails;
import hello.examples.controls.PokemonListCell;
import hello.examples.dtos.Pokemon;
import hello.examples.models.DebouncedStringProperty;
import hello.examples.services.PokemonService;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;

import java.util.Locale;

public class Pokedex extends StackPane implements FxmlComponent {
    public Pokedex() {
        loadTemplate();
    }

    private final PokemonService service = new PokemonService();
    private final ObjectProperty<Pokemon> selectedPokemon = new SimpleObjectProperty<>();
    private final DebouncedStringProperty search = new DebouncedStringProperty(500);
    private final ObservableList<Pokemon> pokemons = FXCollections.observableArrayList();
    private final FilteredList<Pokemon> filteredPokemons = new FilteredList<>(pokemons, pokemon -> true);

    @FXML
    private TextField pokemonSearch;

    @FXML
    private ListView<Pokemon> pokemonList;

    @FXML
    private StackPane loadingOverlay;

    @FXML
    private BorderPane pokemonContent;

    @FXML
    private void nextPage() {
        pokemonList.getSelectionModel().clearSelection();
        service.next();
    }

    @FXML
    private void initialize() {
        // wiring states and events
        search.bind(pokemonSearch.textProperty());
        search.addListener((_, _, value) -> {
            String query = value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
            filteredPokemons.setPredicate(pokemon ->
                    query.isEmpty()
                            || pokemon.name().toLowerCase(Locale.ROOT).contains(query)
                            || Long.toString(pokemon.id()).contains(query));
        });
        loadingOverlay.visibleProperty().bind(service.runningProperty());
        loadingOverlay.managedProperty().bind(loadingOverlay.visibleProperty());
        pokemonList.setCellFactory(listView -> new PokemonListCell());
        pokemonList.setItems(filteredPokemons);
        service.setOnSucceeded(event ->
                pokemons.addAll(service.getValue().pokemons()));
        pokemonList.getSelectionModel().selectedItemProperty().addListener((_, _, pokemon) ->
                selectedPokemon.set(pokemon));
        // initial state
        service.restart();
        selectedPokemon.addListener((_, _, newValue) -> {
            if (newValue != null) {
                pokemonContent.setRight(new PokemonDetails(newValue));
            } else {
                pokemonContent.setRight(null);
            }
        });
    }
}
