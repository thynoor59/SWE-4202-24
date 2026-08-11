package kenakata.order;

import java.util.List;

public class DeliveryCalculator {
    private static final long DHAKA_BASE = 60;
    private static final long DHAKA_PER_KG = 20;
    private static final long OUTSIDE_BASE = 120;
    private static final long OUTSIDE_PER_KG = 35;
    private static final long COLD_CHAIN = 50;

    public long calculate(Zone zone, List<Line> lines) {
        long totalWeight = 0;
        long coldChainCount = 0;

        for (Line line : lines) {
            totalWeight += line.weightInGrams();
            if (line.isColdChain()) {
                coldChainCount++;
            }
        }

        if (totalWeight == 0) {
            return 0;
        }

        long billedKg = (long) Math.ceil(totalWeight / 1000.0);

        long deliveryCharge;
        if (zone == Zone.DHAKA) {
            deliveryCharge = DHAKA_BASE + billedKg * DHAKA_PER_KG;
        } else {
            deliveryCharge = OUTSIDE_BASE + billedKg * OUTSIDE_PER_KG;
        }

        return deliveryCharge + coldChainCount * COLD_CHAIN;
    }
}
