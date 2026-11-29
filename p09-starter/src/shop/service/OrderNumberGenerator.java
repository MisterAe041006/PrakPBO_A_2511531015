package shop.service;

/** Membuat nomor invoice berurutan: INV-1001, INV-1002, ... */
public class OrderNumberGenerator {
    private static final OrderNumberGenerator INSTANCE = new OrderNumberGenerator();

    private int counter = 1000;

    private OrderNumberGenerator() { }

    public static OrderNumberGenerator getInstance() {
        return INSTANCE;
    }

    public String next() {
        counter++;
        return "INV-" + counter;
    }
}