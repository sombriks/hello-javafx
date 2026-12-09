package hello.examples.services;

import hello.examples.client.PokeApi;
import hello.examples.dtos.PokemonPage;
import javafx.animation.PauseTransition;
import javafx.beans.property.LongProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.concurrent.Service;
import javafx.concurrent.Task;
import javafx.util.Duration;

/**
 * debounced, remote state
 */
public class PokemonService extends Service<PokemonPage> {

    private final LongProperty offset = new SimpleLongProperty(0);
    private final LongProperty limit = new SimpleLongProperty(10);
    private final PauseTransition restartDebounce = new PauseTransition(Duration.millis(250));

    public PokemonService() {
        restartDebounce.setOnFinished(event -> restart());
        offset.addListener((observable, oldValue, newValue) -> restartDebounce.playFromStart());
        limit.addListener((observable, oldValue, newValue) -> restartDebounce.playFromStart());
    }

    public LongProperty limitProperty() {
        return limit;
    }

    public LongProperty offsetProperty() {
        return offset;
    }

    public void next() {
        offset.set(offset.get() + limit.get());
    }

    @Override
    protected Task<PokemonPage> createTask() {
        final long currentOffset = offset.get();
        final long currentLimit = limit.get();
        // this happens in another thread, so we get values here, outside
        return new Task<PokemonPage>() {
            @Override
            protected PokemonPage call() throws Exception {
                return PokeApi.INSTANCE.listPokemons(currentOffset, currentLimit);
            }
        };
    }
}
