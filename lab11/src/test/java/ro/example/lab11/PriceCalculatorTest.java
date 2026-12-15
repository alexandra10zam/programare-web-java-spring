package ro.example.lab11;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ro.example.lab11.service.PriceCalculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// Teste unitare: o singura clasa, fara Spring, fara baza de date. Ruleaza in milisecunde.
class PriceCalculatorTest {

    private PriceCalculator calculator;

    // Setup (fixture): ruleaza inaintea FIECARUI test, deci fiecare test primeste un obiect nou.
    @BeforeEach
    void setUp() {
        calculator = new PriceCalculator();
    }

    // ===== Exercitiul 1 =====

    @Test
    @DisplayName("Studentii au 20% reducere")
    void studentGets20PercentDiscount() {
        // Arrange
        double ticketPrice = 35;
        int seats = 2;

        // Act
        double total = calculator.total(ticketPrice, seats, true);

        // Assert
        assertEquals(56.0, total, 0.001);
    }

    @Test
    @DisplayName("Fara reducere: pret x locuri")
    void totalWithoutDiscount() {
        double total = calculator.total(35, 2, false);

        assertEquals(70.0, total, 0.001);
    }

    @Test
    @DisplayName("0 locuri -> IllegalArgumentException")
    void zeroSeatsThrowsException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> calculator.total(35, 0, false));

        assertEquals("Numarul de locuri trebuie sa fie pozitiv", exception.getMessage());
    }

    // ===== Exercitiul 2 =====

    // Acelasi test, rulat pentru fiecare rand din tabel: pret, locuri, student, total asteptat.
    @ParameterizedTest(name = "{0} RON x {1} locuri, student={2} -> {3}")
    @CsvSource({
            "35, 2, false, 70.0",
            "35, 2, true,  56.0",
            "30, 3, false, 90.0",
            "30, 4, false, 108.0",
            "30, 4, true,  86.4",
            "25, 1, true,  20.0"
    })
    void totalFollowsThePriceRules(double ticketPrice, int seats, boolean student, double expected) {
        assertEquals(expected, calculator.total(ticketPrice, seats, student), 0.001);
    }
}
