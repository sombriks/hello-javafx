package hello.examples.models;

import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/**
 * Another cool reactive primitive: debounced property
 */
public class DebouncedProperty extends SimpleStringProperty {

    private static final ThreadFactory DAEMON_THREAD_FACTORY = runnable -> {
        Thread thread = new Thread(runnable, "debounced-property");
        thread.setDaemon(true);
        return thread;
    };
    private static final ScheduledExecutorService SCHEDULER =
            Executors.newSingleThreadScheduledExecutor(DAEMON_THREAD_FACTORY);

    private final Object taskLock = new Object();
    private long debounceTime;
    private long revision;
    private ScheduledFuture<?> pendingTask;

    private ObservableValue<? extends String> boundSource;
    private final ChangeListener<String> sourceListener = (obs, oldVal, newVal) -> scheduleUpdate(newVal);

    public DebouncedProperty() {
        this(1000L);
    }

    public DebouncedProperty(long debounceTime) {
        super();
        validateDebounceTime(debounceTime);
        this.debounceTime = debounceTime;
    }

    public long getDebounceTime() {
        synchronized (taskLock) {
            return debounceTime;
        }
    }

    public void setDebounceTime(long debounceTime) {
        validateDebounceTime(debounceTime);
        synchronized (taskLock) {
            this.debounceTime = debounceTime;
        }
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
        if (!observable.equals(this.boundSource)) {
            unbind();
            this.boundSource = observable;
            this.boundSource.addListener(sourceListener);
            scheduleUpdate(observable.getValue());
        }
    }

    @Override
    public void unbind() {
        if (this.boundSource != null) {
            this.boundSource.removeListener(sourceListener);
            this.boundSource = null;
        }
    }

    @Override
    public boolean isBound() {
        return this.boundSource != null;
    }

    private void scheduleUpdate(String newValue) {
        synchronized (taskLock) {
            if (pendingTask != null) {
                pendingTask.cancel(false);
            }

            long currentRevision = ++revision;
            pendingTask = SCHEDULER.schedule(
                    () -> Platform.runLater(() -> commit(newValue, currentRevision)),
                    debounceTime,
                    TimeUnit.MILLISECONDS
            );
        }
    }

    private void commit(String value, long taskRevision) {
        synchronized (taskLock) {
            if (taskRevision != revision) {
                return;
            }

            pendingTask = null;
            super.set(value);
        }
    }

    private static void validateDebounceTime(long debounceTime) {
        if (debounceTime < 0) {
            throw new IllegalArgumentException("Debounce time must not be negative");
        }
    }
}
