package me.example.yaml.exception;

import me.example.yaml.exception.core.YamlException;

public class YamlInterpreterException extends YamlException {

    public YamlInterpreterException(String message) {
        super(message);
    }

    public YamlInterpreterException() {}

    public YamlInterpreterException(String message, Throwable cause) {
        super(message, cause);
    }

    public YamlInterpreterException(Throwable cause) {
        super(cause);
    }
}
