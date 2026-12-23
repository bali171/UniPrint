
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
    void studentDiscountAppliesOnlyToPrinting() {
        assertAmount(235.0,
                service.submit("COLOR", 10, "STUDENT", true, false));
    }

    @Test
    void minimumPageCountIsAccepted() {
        assertAmount(5.0,
                service.submit("BW", 1, "STAFF", false, false));
    }

    @Test
    void maximumPageCountIsAccepted() {
        assertAmount(2500.0,
                service.submit("BW", 500, "STAFF", false, false));
    }

    @Test
    void zeroPagesAreRejected() {
        assertRejected("BW", 0, "STAFF");
    }

    @Test
    void moreThan500PagesAreRejected() {
        assertRejected("BW", 501, "STAFF");
    }

    @Test
    void unknownPrintTypeIsRejected() {
        assertRejected("PHOTO", 10, "STAFF");
    }

    @Test
    void unknownCustomerIsRejected() {
        assertRejected("BW", 10, "GUEST");
    }

    @Test
    void nullPrintTypeIsRejected() {
        assertRejected(null, 10, "STAFF");
    }

    @Test
    void nullCustomerIsRejected() {
        assertRejected("BW", 10, null);
    }

    private void assertRejected(String type, int pages, String customer) {
        assertThrows(IllegalArgumentException.class,
                () -> service.submit(type, pages, customer, false, false));

        assertTrue(service.getHistory().isEmpty(),
                "Rejected order must not be saved");
    }

    private void assertAmount(double expected, String result) {
        assertTrue(result.startsWith("OK:"));
        assertEquals(expected,
                Double.parseDouble(result.substring(3)), 0.000001);
    }
}
