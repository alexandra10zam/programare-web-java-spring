package ro.example.lab10.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

// O rezervare: un client rezerva un numar de locuri la o proiectie.
@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // TODO 1.1: Mai multe rezervari apartin aceluiasi client. Inlocuiti @Transient cu:
    //   @ManyToOne(optional = false)
    //   @JoinColumn(name = "customer_id")
    @Transient
    private Customer customer;

    // TODO 1.2: Mai multe rezervari sunt la aceeasi proiectie. La fel, cu coloana "screening_id".
    @Transient
    private Screening screening;

    @Column(nullable = false)
    private int seats;

    // TODO 1.3: Salvati statusul ca text, intr-o coloana obligatorie:
    //   @Enumerated(EnumType.STRING)
    //   @Column(nullable = false, length = 10)
    private BookingStatus status = BookingStatus.CONFIRMED;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    protected Booking() {
    }

    public Booking(Customer customer, Screening screening, int seats) {
        this.customer = customer;
        this.screening = screening;
        this.seats = seats;
    }

    public Long getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Screening getScreening() {
        return screening;
    }

    public int getSeats() {
        return seats;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
