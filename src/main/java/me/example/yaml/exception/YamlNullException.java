package me.example.yaml.exception;

import me.example.yaml.value.abs.YamlValue;

public class YamlNullException extends YamlDeserializationException {

    public YamlNullException() {
    }

    public YamlNullException(String fieldName) {
        super(fieldName + " cannot be null");
    }

    public YamlNullException(YamlValue field) {
        this(field.toString());
    }
}

