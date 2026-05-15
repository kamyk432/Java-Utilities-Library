package me.example.yaml.exception;

import me.example.yaml.exception.core.YamlException;

public class YamlAdapterException extends YamlException {

    public YamlAdapterException(String message) {
        super(message);
    }

    public YamlAdapterException() {
    }

    public YamlAdapterException(String message, Throwable cause) {
        super(message, cause);
    }

    public YamlAdapterException(Throwable cause) {
        super(cause);
    }
}
