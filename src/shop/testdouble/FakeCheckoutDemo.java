package shop.testdouble;

import shop.discount.NoDiscount;
import shop.exception.PaymentFailedException;
import shop.model.Address;
import shop.model.Order;
import shop.model.PhysicalProduct;
import shop.service.CheckoutService;
import shop.service.InvoicePrinter;
import shop.service.Notifier;
import shop.service.OrderCalculator;

/** Demo rekonstruksi sesuai perilaku L3.7 pada modul. */
public class FakeCheckoutDemo {
    public static void main(String[] args) throws PaymentFailedException {
        Order order = new Order("ORD-FAKE", new Address("Penguji", "Padang"))
                .add(new PhysicalProduct("KOPI", "Kopi Gayo 250g", 85_000, 300), 1);
        FakePaymentMethod payment = new FakePaymentMethod();
        CheckoutService checkout = new CheckoutService(
                new OrderCalculator(10_000), new InvoicePrinter(), new Notifier());
        checkout.checkout(order, new NoDiscount(), payment);
        System.out.println("Sesuai harapan (95000, 1 kali)? "
                + (payment.getLastAmount() == 95_000 && payment.getCallCount() == 1));
    }
}
