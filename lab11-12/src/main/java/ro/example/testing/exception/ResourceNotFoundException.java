package ro.example.testing.exception;

// Aruncata cand o resursa nu exista (404).
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
