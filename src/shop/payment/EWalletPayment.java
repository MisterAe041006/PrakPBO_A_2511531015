package shop.payment;

import shop.exception.InsufficientBalanceException;
import shop.exception.PaymentFailedException;

public class EWalletPayment implements PaymentMethod {
    private long balance;

    public EWalletPayment(long balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Saldo tidak boleh negatif");
        }
        this.balance = balance;
    }

    @Override
    public String name() {
        return "E-Wallet";
    }

    @Override
    public void pay(long amount) throws PaymentFailedException {
        if (amount < 0) {
            throw new PaymentFailedException("Jumlah pembayaran tidak boleh negatif");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException(amount, balance);
        }
        balance -= amount;
    }

    public long getBalance() {
        return balance;
    }
}
