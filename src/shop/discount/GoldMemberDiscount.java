package shop.discount;

public class GoldMemberDiscount implements DiscountStrategy {
    private final int percent;

    public GoldMemberDiscount(int percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Diskon harus antara 0 dan 100");
        }
        this.percent = percent;
    }

    @Override
    public long discountFor(long subtotal) {
        return subtotal * percent / 100;
    }
}
