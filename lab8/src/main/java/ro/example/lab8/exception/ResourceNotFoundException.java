package ro.example.lab8.exception;

// Aruncata cand un film sau un actor nu exista (404).
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
