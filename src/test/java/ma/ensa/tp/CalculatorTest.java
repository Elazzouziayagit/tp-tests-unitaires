package ma.ensa.tp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    // ==========================================
    // 1. CAS NORMAUX (Étape 4.2)
    // ==========================================

    @Test
    void additionDeuxEntiers() {
        Calculator calculator = new Calculator();
        assertEquals(8, calculator.add(5, 3));
    }

    @Test
    void soustractionResultatNegatif() {
        Calculator calculator = new Calculator();
        assertEquals(-2, calculator.subtract(3, 5));
    }

    @Test
    void multiplicationDeuxEntiers() {
        Calculator calculator = new Calculator();
        assertEquals(24, calculator.multiply(6, 4));
    }

    @Test
    void divisionNormale() {
        Calculator calculator = new Calculator();
        assertEquals(3.5, calculator.divide(7, 2), 1e-9);
    }

    @Test
    void calculTotalNormal() {
        Calculator calculator = new Calculator();
        assertEquals(360.0, calculator.calculateTotal(120, 3), 1e-9);
    }

    @Test
    void appliquerRemiseNormale() {
        Calculator calculator = new Calculator();
        assertEquals(450.0, calculator.applyDiscount(500, 10), 1e-9);
    }

    // ==========================================
    // 2. CAS LIMITES ET EXCEPTIONS (Étape 6.1)
    // ==========================================

    @Test
    void multiplicationParZero() {
        Calculator calculator = new Calculator();
        assertEquals(0, calculator.multiply(8, 0));
    }

    @Test
    void divisionZeroParNombre() {
        Calculator calculator = new Calculator();
        assertEquals(0.0, calculator.divide(0, 5), 1e-9);
    }

    @Test
    void divisionParZeroDoitLeverException() {
        Calculator calculator = new Calculator();
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
    }

    @Test
    void calculTotalAvecQuantiteZero() {
        Calculator calculator = new Calculator();
        assertEquals(0.0, calculator.calculateTotal(0, 2), 1e-9);
    }

    @Test
    void calculTotalPrixNegatifDoitLeverException() {
        Calculator calculator = new Calculator();
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateTotal(-10, 2));
    }

    @Test
    void calculTotalQuantiteZeroDoitLeverException() {
        Calculator calculator = new Calculator();
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateTotal(10, 0));
    }

    @Test
    void appliquerRemiseTauxZero() {
        Calculator calculator = new Calculator();
        assertEquals(500.0, calculator.applyDiscount(500, 0), 1e-9);
    }

    @Test
    void appliquerRemiseTauxCent() {
        Calculator calculator = new Calculator();
        assertEquals(0.0, calculator.applyDiscount(500, 100), 1e-9);
    }

    @Test
    void appliquerRemiseMontantNegatifDoitLeverException() {
        Calculator calculator = new Calculator();
        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(-100, 10));
    }

    @Test
    void appliquerRemiseTauxNegatifDoitLeverException() {
        Calculator calculator = new Calculator();
        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(100, -1));
    }

    @Test
    void appliquerRemiseTauxSuperieurACentDoitLeverException() {
        Calculator calculator = new Calculator();
        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(101, 101));
    }
}