package ro.example.lab9.exception;

// Aruncata cand nu mai sunt destule locuri (409). Fiind RuntimeException, produce rollback.
public class NotEnoughSeatsException extends RuntimeException {

    public NotEnoughSeatsException(String message) {
        super(message);
    }
}
