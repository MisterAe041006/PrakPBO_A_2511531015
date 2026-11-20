package shop.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Order {
    private final String orderId;
    private final Address address;
    private final List<Line> lines = new ArrayList<>();

    public Order(String orderId, Address address) {
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("ID pesanan wajib diisi");
        }
        this.orderId = orderId;
        this.address = Objects.requireNonNull(address, "Alamat wajib diisi");
    }

    public String getOrderId() {
        return orderId;
    }

    public Address getAddress() {
        return address;
    }

    public Order add(Product product, int qty) {
        lines.add(new Line(product, qty));
        return this;
    }

    public List<Line> lines() {
        return Collections.unmodifiableList(lines);
    }

    public record Line(Product product, int qty) {
        public Line {
            Objects.requireNonNull(product, "Produk wajib diisi");
            if (qty <= 0) {
                throw new IllegalArgumentException("Jumlah harus lebih dari 0");
            }
        }

        public long total() {
            return product.getPrice() * qty;
        }
    }
}
