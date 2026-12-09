package hello.examples.models;

import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.util.Duration;

/**
 * Another cool reactive primitive: debounced property
 */
public class DebouncedStringProperty extends SimpleStringProperty {

    private final PauseTransition debounce = new PauseTransition();
    private final SimpleStringProperty debouncedValue = new SimpleStringProperty();
    private final ChangeListener<String> sourceListener = (obs, oldVal, newVal) -> scheduleUpdate(newVal);
    private volatile long debounceTime;
    private String pendingValue;
    private ObservableValue<? extends String> boundSource;

    public DebouncedStringProperty() {
        this(1000L);
    }

    public DebouncedStringProperty(long debounceTime) {
        super();
        validateDebounceTime(debounceTime);
        this.debounceTime = debounceTime;
        this.debounce.setOnFinished(event -> {
            if (boundSource == null) {
                super.set(pendingValue);
            } else {
                debouncedValue.set(pendingValue);
            }
        });
    }

    private static void validateDebounceTime(long debounceTime) {
        if (debounceTime < 0) {
            throw new IllegalArgumentException("Debounce time must not be negative");
        }
    }

    public long getDebounceTime() {
        return debounceTime;
    }

    public void setDebounceTime(long debounceTime) {
        validateDebounceTime(debounceTime);
        this.debounceTime = debounceTime;
    }

    @Override
    public void set(String newValue) {
        if (isBound()) {
            throw new RuntimeException("A bound value cannot be set.");
        }
        scheduleUpdate(newValue);
    }

    @Override
    public void setValue(String value) {
        set(value);
    }

    @Override
    public void bind(ObservableValue<? extends String> observable) {
        if (observable == null) {
            throw new NullPointerException("Cannot bind to null");
        }
        if (observable.equals(this.boundSource)) {
            return;
        }
        unbind();
        super.bind(debouncedValue);
        this.boundSource = observable;
        this.boundSource.addListener(sourceListener);
        scheduleUpdate(observable.getValue());
    }

    @Override
    public void unbind() {
        if (this.boundSource != null) {
            this.boundSource.removeListener(sourceListener);
            this.boundSource = null;
            debounce.stop();
            super.unbind();
        }
    }

    private void scheduleUpdate(String newValue) {
        Runnable restartDebounce = () -> {
            pendingValue = newValue;
            debounce.setDuration(Duration.millis(debounceTime));
            debounce.playFromStart();
        };
        if (Platform.isFxApplicationThread()) {
            restartDebounce.run();
        } else {
            Platform.runLater(restartDebounce);
        }
    }
}
