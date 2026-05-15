package me.example.yaml.exception;

import me.example.reflection.TypeToken;
import me.example.yaml.value.abs.YamlValue;

import java.lang.reflect.Type;

public class YamlDeserializationException extends YamlAdapterException {

    public YamlDeserializationException() {}

    public YamlDeserializationException(String message) {
        this(message, (YamlDeserializationException) null);
    }

    public YamlDeserializationException(String message, Throwable cause) {
        super(message, cause);
    }

    public YamlDeserializationException(String input, String target) {
        this(input, target, null);
    }

    public YamlDeserializationException(String input, String target, Throwable cause) {
        this("Couldn't deserialize " + input + " to " + target, cause);
    }

    public YamlDeserializationException(YamlValue input, Type target) {
        this(String.valueOf(input), target.getTypeName(), null);
    }


    public YamlDeserializationException(YamlValue input, Type target, Throwable cause) {
        this(String.valueOf(input), target.getTypeName(), cause);
    }


    public YamlDeserializationException(YamlValue input, TypeToken<?> target) {
        this(input, target.getType());
    }

    public YamlDeserializationException(YamlValue input, TypeToken<?> target, Throwable cause) {
        this(input, target.getType(), cause);
    }
}
