package kenakata.catalog;

import kenakata.order.AddOn;

public class GiftWrap extends AddOn {
    private static final long CHARGE = 50;

    @Override
    public String label() { return "Gift wrapping"; }

    @Override
    public long totalCharge() { return CHARGE; }

    @Override
    public long totalVat() {
        return (long) Math.ceil(CHARGE * 7.5 / 100.0);
    }
}
