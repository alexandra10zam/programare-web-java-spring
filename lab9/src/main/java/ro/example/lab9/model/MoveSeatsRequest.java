package ro.example.lab9.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

// Body-ul cererii POST /api/screenings/move: clientul isi muta locurile la alta proiectie.
public class MoveSeatsRequest {

    @NotNull
    private Long fromScreeningId;

    @NotNull
    private Long toScreeningId;

    @Min(1)
    private int seats;

    public Long getFromScreeningId() {
        return fromScreeningId;
    }

    public void setFromScreeningId(Long fromScreeningId) {
        this.fromScreeningId = fromScreeningId;
    }

    public Long getToScreeningId() {
        return toScreeningId;
    }

    public void setToScreeningId(Long toScreeningId) {
        this.toScreeningId = toScreeningId;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }
}
