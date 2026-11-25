package shop.exception;

public class InsufficientBalanceException extends PaymentFailedException {
    private static final long serialVersionUID = 1L;
    private final long needed;
    private final long available;

    public InsufficientBalanceException(long needed, long available) {
        super("Saldo tidak cukup: perlu Rp" + needed + ", tersedia Rp" + available);
        this.needed = needed;
        this.available = available;
    }

    public long getNeeded() {
        return needed;
    }

    public long getAvailable() {
        return available;
    }

    public long getShortfall() {
        return needed - available;
    }
}