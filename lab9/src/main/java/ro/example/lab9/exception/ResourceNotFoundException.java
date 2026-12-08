package ro.example.lab9.exception;

// Aruncata cand un film sau o proiectie nu exista (404).
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
