package ru.uniprint;

public class PrintOrder {
    private final PrintType type;
    private final int pages;
    private final CustomerType customer;
    private final double total;

    public PrintOrder(PrintType type, int pages, CustomerType customer, double total) {
        this.type = type;
        this.pages = pages;
        this.customer = customer;
        this.total = total;
    }

    public PrintType getType() {
        return type;
    }

    public int getPages() {
        return pages;
    }

    public CustomerType getCustomer() {
        return customer;
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return type + ";" + pages + ";" + customer + ";" + total;
    }
}