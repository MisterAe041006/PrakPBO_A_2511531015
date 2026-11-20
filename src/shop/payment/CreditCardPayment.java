package shop.payment;

import shop.exception.InsufficientBalanceException;
import shop.exception.PaymentFailedException;

public class CreditCardPayment implements PaymentMethod {
    private final long limit;
    private long usedCredit;

    public CreditCardPayment(long limit) {
        if (limit < 0) {
            throw new IllegalArgumentException("Limit tidak boleh negatif");
        }
        this.limit = limit;
    }

    @Override
    public String name() {
        return "Kartu Kredit";
    }

    @Override
    public void pay(long amount) throws PaymentFailedException {
        if (amount < 0) {
            throw new PaymentFailedException("Jumlah pembayaran tidak boleh negatif");
        }
        long available = limit - usedCredit;
        if (amount > available) {
            throw new InsufficientBalanceException(amount, available);
        }
        usedCredit += amount;
    }

    public long getUsedCredit() {
        return usedCredit;
    }
}
