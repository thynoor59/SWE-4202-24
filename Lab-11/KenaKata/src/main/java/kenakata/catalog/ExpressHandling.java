package kenakata.catalog;

import kenakata.order.AddOn;

public class ExpressHandling extends AddOn {
    private static final long CHARGE = 120;

    @Override
    public String label() { return "Express handling"; }

    @Override
    public long totalCharge() { return CHARGE; }

    @Override
    public long totalVat() {
        return (long) Math.ceil(CHARGE * 7.5 / 100.0);
    }
}