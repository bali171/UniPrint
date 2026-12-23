package ru.uniprint;

public class Main {
    public static void main(String[] args) {
        PrintService service = new PrintService();

        System.out.println(service.submit(
                PrintType.BW, 10, CustomerType.STAFF, false, false));

        System.out.println(service.submit(
                PrintType.COLOR, 10, CustomerType.STAFF, false, true));

        System.out.println("Report:");
        System.out.println(service.getReport());
    }
}