package ro.example.lab10.exception;

// Nu mai sunt destule locuri la proiectie (409).
public class NotEnoughSeatsException extends RuntimeException {

    public NotEnoughSeatsException(String message) {
        super(message);
    }
}
