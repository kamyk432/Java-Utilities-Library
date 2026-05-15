package me.example.exception.runtime;

//unsure: po co ta klasa??
public class DuplicateKeyException extends DuplicateValueException {

    public DuplicateKeyException(String message) {
        super(message);
    }

    public DuplicateKeyException() {
    }
}
