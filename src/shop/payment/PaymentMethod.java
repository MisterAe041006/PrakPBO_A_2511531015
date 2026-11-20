package shop.payment;

import shop.exception.PaymentFailedException;

public interface PaymentMethod {
    String name();
    void pay(long amount) throws PaymentFailedException;
}
