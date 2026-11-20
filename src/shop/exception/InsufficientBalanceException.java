package shop.exception;

import shop.util.Rupiah;

public class InsufficientBalanceException extends PaymentFailedException {
    private static final long serialVersionUID = 1L;
    private final long required;
    private final long available;

    public InsufficientBalanceException(long required, long available) {
        super("saldo e-wallet " + Rupiah.format(available)
                + " tidak cukup untuk " + Rupiah.format(required));
        this.required = required;
        this.available = available;
    }

    public long getRequired() {
        return required;
    }

    public long getAvailable() {
        return available;
    }

    public long getShortfall() {
        return required - available;
    }
}
