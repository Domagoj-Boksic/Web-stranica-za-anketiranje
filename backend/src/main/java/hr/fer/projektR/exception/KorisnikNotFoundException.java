package hr.fer.projektR.exception;

import hr.fer.projektR.exception.base.NotFoundException;

public class KorisnikNotFoundException extends NotFoundException {
    public KorisnikNotFoundException(String message) {
        super(message);
    }
}
