/*
 * Hard: Design a settings store with typed keys, defaults, and validation.
 * Store settings of different types together and retrieve each using its own
 * type, without unchecked casts. Keys with the same name may have distinct types.
 */
package com.bridgelabz.java_generics;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;

public class TypedSettings {
    public record Key<T>(String name, Class<T> type, T defaultValue, Predicate<? super T> validator) {
        public Key {
            // Store the values needed by the key.
            Objects.requireNonNull(name);
            Objects.requireNonNull(type);
            Objects.requireNonNull(validator);
            if (!validator.test(type.cast(Objects.requireNonNull(defaultValue)))) {
                throw new IllegalArgumentException("Invalid default for " + name);
            }
        }
    }

    private final Map<Key<?>, Object> values = new HashMap<>();

    public <T> void set(Key<T> key, T value) {
        // Check the runtime type and validate before changing the stored value.
        T typedValue = key.type().cast(Objects.requireNonNull(value));
        if (!key.validator().test(typedValue)) {
            throw new IllegalArgumentException("Invalid value for " + key.name());
        }
        values.put(key, typedValue);
    }

    public <T> T get(Key<T> key) {
        // The class token recovers the key's declared type from the mixed map.
        return key.type().cast(values.getOrDefault(key, key.defaultValue()));
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Key<Integer> retryLimit = new Key<>("retries", Integer.class, 3, limit -> limit >= 0);
        Key<String> retryLabel = new Key<>("retries", String.class, "default", label -> !label.isBlank());
        TypedSettings settings = new TypedSettings();
        assert settings.get(retryLimit) == 3;
        settings.set(retryLimit, 5);
        settings.set(retryLabel, "standard");
        try {
            settings.set(retryLimit, -1);
            throw new AssertionError("Expected the negative retry limit to be rejected");
        } catch (IllegalArgumentException expected) {
            assert settings.get(retryLimit) == 5;
        }
        assert settings.get(retryLabel).equals("standard");
        System.out.println(settings.get(retryLabel) + ": " + settings.get(retryLimit));
    }
}
