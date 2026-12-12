package hr.fer.projektR.exception;

import hr.fer.projektR.exception.base.NotFoundException;

public class AnketaNotFoundException extends NotFoundException {
    public AnketaNotFoundException(String message) {
        super(message);
    }
}
