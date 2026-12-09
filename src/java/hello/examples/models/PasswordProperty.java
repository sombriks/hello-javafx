package hello.examples.models;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.SimpleStringProperty;

public class PasswordProperty extends SimpleStringProperty implements FeedbackStringProperty {

    private final BooleanBinding valid = Bindings.createBooleanBinding(
            () -> {
                String value = get();
                return value != null
                        && value.matches("(?=.{6,}$)(?=.*[A-Z])(?=.*[0-9])(?=.*[^A-Za-z0-9\\s]).*");
            },
            this
    );

    public static String sanitize(String value) {
        if (value == null) return null;

        StringBuilder sanitized = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char character = value.charAt(i);
            if (!Character.isISOControl(character)) {
                sanitized.append(character);
            }
        }
        return sanitized.toString();
    }

    public BooleanBinding validBinding() {
        return valid;
    }

    @Override
    public void set(String newValue) {
        super.set(sanitize(newValue));
    }

    @Override
    public void setValue(String value) {
        set(value);
    }
}
