package hello.examples.models;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * now, this is more like a writable computed property, only better!
 */
public class EmailProperty extends SimpleStringProperty {

    private static final Pattern ALLOWED_TEXT_PATTERN = Pattern.compile(
            "[A-Za-z0-9.!#$%&'*+/=?^_`{|}~@-]*"
    );

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[A-Za-z0-9!#$%&'*+/=?^_`{|}~-]+)*@[A-Za-z0-9]+(?:[A-Za-z0-9-]*[A-Za-z0-9])?(?:\\.[A-Za-z0-9]+(?:[A-Za-z0-9-]*[A-Za-z0-9])?)+$"
    );

    private final BooleanBinding valid = Bindings.createBooleanBinding(
            () -> {
                String value = get();
                return value != null && EMAIL_PATTERN.matcher(value).matches();
            },
            this
    );

    public static boolean isAllowedText(String value) {
        return value == null || ALLOWED_TEXT_PATTERN.matcher(value).matches();
    }

    public static String sanitize(String value) {
        if (value == null) return null;

        StringBuilder sanitized = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char character = value.charAt(i);
            if (ALLOWED_TEXT_PATTERN.matcher(String.valueOf(character)).matches()) {
                sanitized.append(character);
            }
        }
        return sanitized.toString();
    }

    public BooleanBinding validBinding() {
        return valid;
    }

    // so cool
    public void feedbackBinding(StringProperty target) {
        bindBidirectional(target);
        addListener((observable, oldValue, newValue) -> {
            if (!Objects.equals(target.get(), newValue)) {
                target.set(newValue);
            }
        });
    }

    @Override
    public void set(String newValue) {
        String sanitized = sanitize(newValue);
        super.set(sanitized);
    }

    @Override
    public void setValue(String value) {
        set(value);
    }
}
