package ro.example.testing.exception;

// O regula de business a rezervarilor nu e respectata (409): limita de locuri, rezervare deja anulata.
public class BookingRuleException extends RuntimeException {

    public BookingRuleException(String message) {
        super(message);
    }
}
