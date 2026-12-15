package ro.example.testing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ro.example.testing.service.PriceCalculator;

import static org.junit.jupiter.api.Assertions.*;

// Exercitiul 1 - TEST UNITAR: o singura clasa, fara Spring, fara baza de date. Ruleaza in milisecunde.
class PriceCalculatorTest {

    private PriceCalculator calculator;

    // Fixture: ruleaza inaintea FIECARUI test, deci fiecare test primeste un obiect nou.
    @BeforeEach
    void setUp() {
        calculator = new PriceCalculator();
    }

    // Exemplu complet, cu cele trei parti ale unui test unitar.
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

    // TODO 1.1: Completati testul parametrizat cu un singur assertEquals:
    //   assertEquals(expected, calculator.total(ticketPrice, seats, student), 0.001);
    //   (al treilea parametru e toleranta pentru double). Rulati testul.
    // TODO 1.2: Unele randuri pica. Cititi regulile din service/PriceCalculator, gasiti bug-ul si corectati-l.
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
        fail("TODO 1.1");
    }

    // TODO 1.3 (Bonus): 0 locuri -> IllegalArgumentException:
    //   assertThrows(IllegalArgumentException.class, () -> calculator.total(35, 0, false));
    @Test
    @DisplayName("Bonus: 0 locuri -> IllegalArgumentException")
    void zeroSeatsThrowsException() {
        fail("TODO 1.3");
    }
}
