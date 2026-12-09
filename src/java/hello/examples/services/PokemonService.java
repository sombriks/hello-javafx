package hello.examples.services;

import hello.examples.dtos.PokemonPage;
import javafx.concurrent.Service;
import javafx.concurrent.Task;

public class PokemonService extends Service<PokemonPage> {
    @Override
    protected Task<PokemonPage> createTask() {
        return null;
    }
}
