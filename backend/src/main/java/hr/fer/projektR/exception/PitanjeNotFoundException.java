package hr.fer.projektR.exception;

import hr.fer.projektR.exception.base.NotFoundException;

public class PitanjeNotFoundException extends NotFoundException {
    public PitanjeNotFoundException(String message) {
        super(message);
    }
}
