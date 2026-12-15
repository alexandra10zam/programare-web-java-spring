package ro.example.testing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.example.testing.model.Customer;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // Query derivat (Laboratorul 9): SELECT ... FROM customers WHERE email = ?
    Optional<Customer> findByEmail(String email);
}
