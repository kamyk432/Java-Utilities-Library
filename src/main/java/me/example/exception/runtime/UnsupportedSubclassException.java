package me.example.exception.runtime;

public class UnsupportedSubclassException extends RuntimeException {

    public UnsupportedSubclassException() {
    }

    public UnsupportedSubclassException(String message) {
        super(message);
    }

    public UnsupportedSubclassException(Class<?> subclass) {
        this(subclass.getTypeName() + " is not supported.");
    }
}
