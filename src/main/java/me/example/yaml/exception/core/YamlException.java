package me.example.yaml.exception.core;

public class YamlException extends RuntimeException {
    public YamlException(String message) {
        super(message);
    }

    public YamlException(String message, Throwable cause) {
        super(message, cause);
    }

    public YamlException(Throwable cause) {
        super(cause);
    }

    public YamlException() {
    }
}
