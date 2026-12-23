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
                service.submit(PrintType.BW, 10, CustomerType.STAFF, false, false));
    }

    @Test
    void blackAndWhiteForStudent() {
        assertAmount(45.0,
                service.submit(PrintType.BW, 10, CustomerType.STUDENT, false, false));
    }

    @Test
    void colorWithDelivery() {
        assertAmount(350.0,
                service.submit(PrintType.COLOR, 10, CustomerType.STAFF, false, true));
    }

    @Test
    void studentDiscountAppliesOnlyToPrinting() {
        assertAmount(235.0,
                service.submit(PrintType.COLOR, 10, CustomerType.STUDENT, true, false));
    }

    @Test
    void minimumPageCountIsAccepted() {
        assertAmount(5.0,
                service.submit(PrintType.BW, 1, CustomerType.STAFF, false, false));
    }

    @Test
    void maximumPageCountIsAccepted() {
        assertAmount(2500.0,
                service.submit(PrintType.BW, 500, CustomerType.STAFF, false, false));
    }

    @Test
    void zeroPagesAreRejected() {
        assertRejected(PrintType.BW, 0, CustomerType.STAFF);
    }

    @Test
    void moreThan500PagesAreRejected() {
        assertRejected(PrintType.BW, 501, CustomerType.STAFF);
    }

    @Test
    void nullPrintTypeIsRejected() {
        assertRejected(null, 10, CustomerType.STAFF);
    }

    @Test
    void nullCustomerIsRejected() {
        assertRejected(PrintType.BW, 10, null);
    }

    private void assertRejected(PrintType type, int pages, CustomerType customer) {
        assertThrows(IllegalArgumentException.class,
                () -> service.submit(type, pages, customer, false, false));

        assertTrue(service.getHistory().isEmpty());
    }

    private void assertAmount(double expected, String result) {
        assertTrue(result.startsWith("OK:"));
        assertEquals(expected,
                Double.parseDouble(result.substring(3)), 0.000001);
    }
}