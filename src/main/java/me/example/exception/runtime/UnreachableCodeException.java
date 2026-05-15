package me.example.exception.runtime;

public class UnreachableCodeException extends RuntimeException {

    public UnreachableCodeException() {
        super();
    }

    public UnreachableCodeException(String message) {
        super(message);
    }

}
