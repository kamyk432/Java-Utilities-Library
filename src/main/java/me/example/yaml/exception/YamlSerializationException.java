package me.example.yaml.exception;

public class YamlSerializationException extends YamlAdapterException {

    // todo

    public YamlSerializationException(String message) {
        super(message);
    }

    public YamlSerializationException() {
        super();
    }

    public YamlSerializationException(String message, Throwable cause) {
        super(message, cause);
    }

    public YamlSerializationException(Throwable cause) {
        super(cause);
    }
}
