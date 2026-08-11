package kenakata.order;

import kenakata.exceptions.CouponRejectedException;

public class Coupon {
    private String code;
    private long percentage;
    private long cap;
    private long minimumSpend;
    private int lastValidDay;

    public Coupon(String code, long percentage, long cap, long minimumSpend, int lastValidDay) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Coupon code cannot be null or empty");
        }
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Percentage must be between 0 and 100");
        }
        if (cap < 0) {
            throw new IllegalArgumentException("Cap cannot be negative");
        }
        if (minimumSpend < 0) {
            throw new IllegalArgumentException("Minimum spend cannot be negative");
        }
        if (lastValidDay < 0) {
            throw new IllegalArgumentException("Last valid day cannot be negative");
        }
        this.code = code;
        this.percentage = percentage;
        this.cap = cap;
        this.minimumSpend = minimumSpend;
        this.lastValidDay = lastValidDay;
    }

    public String code() { return code; }

    public long discountOn(long discountableBase, int currentDay) throws CouponRejectedException {
        if (currentDay > lastValidDay) {
            throw new CouponRejectedException("Coupon has expired");
        }
        if (discountableBase < minimumSpend) {
            throw new CouponRejectedException("Order below minimum spend for coupon");
        }
        long discount = (discountableBase * percentage) / 100;
        return Math.min(discount, cap);
    }
}

