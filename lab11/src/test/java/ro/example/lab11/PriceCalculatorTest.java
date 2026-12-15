package ro.example.lab11;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ro.example.lab11.service.PriceCalculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

// Teste unitare: o singura clasa, fara Spring, fara baza de date. Ruleaza in milisecunde.
class PriceCalculatorTest {

    private PriceCalculator calculator;

    // TODO 1.3: Mutati crearea calculatorului intr-o metoda adnotata cu @BeforeEach
    //   (ruleaza inaintea FIECARUI test) si stergeti "new PriceCalculator()" din teste.

    // ===== Exercitiul 1 =====

    // Exemplu complet, cu cele trei parti ale unui test unitar.
    @Test
    @DisplayName("Studentii au 20% reducere")
    void studentGets20PercentDiscount() {
        // Arrange
        calculator = new PriceCalculator();
        double ticketPrice = 35;
        int seats = 2;

        // Act
        double total = calculator.total(ticketPrice, seats, true);

        // Assert
        assertEquals(56.0, total, 0.001);
    }

    // TODO 1.1: Fara reducere, 2 bilete de 35 RON costa 70 RON.
    //   Folositi assertEquals(asteptat, actual, 0.001): al treilea parametru e toleranta pentru double.
    @Test
    @DisplayName("Fara reducere: pret x locuri")
    void totalWithoutDiscount() {
        fail("TODO 1.1");
    }

    // TODO 1.2: Cu 0 locuri, metoda arunca IllegalArgumentException:
    //   IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
    //           () -> calculator.total(35, 0, false));
    //   Apoi verificati mesajul: "Numarul de locuri trebuie sa fie pozitiv".
    @Test
    @DisplayName("0 locuri -> IllegalArgumentException")
    void zeroSeatsThrowsException() {
        fail("TODO 1.2");
    }

    // ===== Exercitiul 2 =====

    // TODO 2.1: Un test parametrizat ruleaza aceeasi verificare pentru fiecare rand din tabel.
    //   Completati corpul metodei cu un singur assertEquals, apoi rulati testul.
    // TODO 2.2: Unele randuri pica. Cititi regulile din PriceCalculator, gasiti bug-ul si corectati-l.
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
        fail("TODO 2.1");
    }
}
