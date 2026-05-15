package me.example.yaml.exception;

import me.example.yaml.exception.core.YamlException;
import me.example.yaml.value.abs.YamlValue;

public class YamlMissingKeyException extends YamlException {

    public YamlMissingKeyException(String message) {
        super(message);
    }

    public YamlMissingKeyException(YamlValue key) {
        super("Missing yaml key: " + key.toString());
    }
}
