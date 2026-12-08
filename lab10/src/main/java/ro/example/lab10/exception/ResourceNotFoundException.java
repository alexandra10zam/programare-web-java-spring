package ro.example.lab10.exception;

// Aruncata cand o resursa nu exista (404).
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
