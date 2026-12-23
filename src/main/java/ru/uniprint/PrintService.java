
package ru.uniprint;

import java.util.ArrayList;
import java.util.List;

public class PrintService {
    private final List<PrintOrder> history = new ArrayList<>();

    public String submit(
            String type,
            int pages,
            String customer,
            boolean urgent,
            boolean delivery) {

        validateOrder(type, pages, customer);

        double total = calculatePrice(
                type, pages, customer, urgent, delivery);

        PrintOrder order = new PrintOrder(type, pages, customer, total);
        history.add(order);

        return "OK:" + String.format(java.util.Locale.US, "%.2f", total);
    }

    private void validateOrder(String type, int pages, String customer) {
        if (type == null || customer == null) {
            throw new IllegalArgumentException("Type and customer cannot be null");
        }

        if (!type.equals("BW") && !type.equals("COLOR")) {
            throw new IllegalArgumentException("Unknown print type");
        }

        if (!customer.equals("STUDENT") && !customer.equals("STAFF")) {
            throw new IllegalArgumentException("Unknown customer");
        }

        if (pages < 1 || pages > 500) {
            throw new IllegalArgumentException("Pages must be between 1 and 500");
        }
    }

    private double calculatePrice(
            String type,
            int pages,
            String customer,
            boolean urgent,
            boolean delivery) {

        double pricePerPage = type.equals("BW") ? 5 : 15;
        double printingCost = pages * pricePerPage;

        if (customer.equals("STUDENT")) {
            printingCost *= 0.9;
        }

        double total = printingCost;

        if (urgent) {
            total += 100;
        }

        if (delivery) {
            total += 200;
        }

        return total;
    }

    public List<PrintOrder> getHistory() {
        return List.copyOf(history);
    }

    public String getReport() {
        StringBuilder report = new StringBuilder();

        for (PrintOrder order : history) {
            report.append(order).append(System.lineSeparator());
        }

        return report.toString();
    }

    public void clearHistory() {
        history.clear();
    }
}
