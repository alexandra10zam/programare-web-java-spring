package ro.example.lab10.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    // unique = true: PostgreSQL nu permite doi clienti cu acelasi email.
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    // TODO 1.4: Partea inversa a relatiei Booking.customer. Inlocuiti @Transient cu:
    //   @OneToMany(mappedBy = "customer")
    @Transient
    @JsonIgnore
    private List<Booking> bookings = new ArrayList<>();

    protected Customer() {
    }

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<Booking> getBookings() {
        return bookings;
    }
}
