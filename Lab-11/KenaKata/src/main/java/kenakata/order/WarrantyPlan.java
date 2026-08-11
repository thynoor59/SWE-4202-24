package kenakata.order;

import kenakata.catalog.CatalogItem;

public class WarrantyPlan extends AddOn {
    private CatalogItem coveredItem;

    public WarrantyPlan(CatalogItem coveredItem) {
        if (coveredItem == null) {
            throw new IllegalArgumentException("Covered item cannot be null");
        }
        this.coveredItem = coveredItem;
    }

    @Override
    public String label() {
        return "Warranty Plan for " + coveredItem.getTitle();
    }

    @Override
    public long totalCharge() {
        return (long) Math.ceil(coveredItem.unitVat() * 10.0 / 100.0);
    }

    @Override
    public long totalVat() {
        return (long) Math.ceil(totalCharge() * 15.0 / 100.0);
    }
}
