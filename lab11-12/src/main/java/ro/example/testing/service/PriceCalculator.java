package ro.example.testing.service;

// Calculeaza pretul unei rezervari. O clasa simpla, fara dependente: ideala pentru primul test unitar.
// Reguli:
//   - total = pretul biletului x numarul de locuri
//   - studentii au 20% reducere
//   - de la 4 locuri in sus (inclusiv 4) se aplica inca 10% reducere de grup
//   - rezultatul se rotunjeste la 2 zecimale
//   - numarul de locuri si pretul trebuie sa fie pozitive, altfel IllegalArgumentException
public class PriceCalculator {

    private static final int GROUP_MIN_SEATS = 4;

    public double total(double ticketPrice, int seats, boolean student) {
        if (seats <= 0) {
            throw new IllegalArgumentException("Numarul de locuri trebuie sa fie pozitiv");
        }
        if (ticketPrice <= 0) {
            throw new IllegalArgumentException("Pretul trebuie sa fie pozitiv");
        }
        double total = ticketPrice * seats;
        if (student) {
            total = total * 0.8;
        }
        if (seats >= GROUP_MIN_SEATS) {
            total = total * 0.9;
        }
        return Math.round(total * 100) / 100.0;
    }
}
