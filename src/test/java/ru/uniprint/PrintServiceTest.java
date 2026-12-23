
package ru.uniprint;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PrintServiceTest {
    private PrintService service;

    @BeforeEach
    void setUp() {
        service = new PrintService();
        service.clearHistory();
    }

    @Test
    void studentDiscountAppliesOnlyToPrinting() {
        assertAmount(235.0,
                service.submit("COLOR", 10, "STUDENT", true, false));
    }

    @Test
    void blackAndWhiteForStaff() {
        assertAmount(50.0,
                service.submit("BW", 10, "STAFF", false, false));
    }

    @Test
    void blackAndWhiteForStudent() {
        assertAmount(45.0,
                service.submit("BW", 10, "STUDENT", false, false));
    }

    @Test
    void colorWithDelivery() {
        assertAmount(350.0,
                service.submit("COLOR", 10, "STAFF", false, true));
    }

    @Test
    void invalidPageCountIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> service.submit("BW", 0, "STAFF", false, false));

        assertTrue(service.getHistory().isEmpty());
    }

    @Test
    void unknownPrintTypeIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> service.submit("PHOTO", 10, "STAFF", false, false));

        assertTrue(service.getHistory().isEmpty());
    }

    private void assertAmount(double expected, String result) {
        assertTrue(result.startsWith("OK:"));
        assertEquals(expected,
                Double.parseDouble(result.substring(3)), 0.000001);
    }
}
