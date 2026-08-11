package kenakata.order;

import kenakata.catalog.CatalogItem;

public class ProductLine extends Line {
    private CatalogItem item;
    private long quantity;
    private boolean insured;

    public ProductLine(CatalogItem item, long quantity) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        this.item = item;
        this.quantity = quantity;
        this.insured = false;
    }

    public CatalogItem item() { return item; }

    @Override
    public long quantity() { return quantity; }

    @Override
    public String label() { return item.getTitle(); }

    @Override
    public long totalCharge() {
        return item.unitVat() * quantity;
    }

    @Override
    public long totalVat() {
        return item.unitVat() * quantity;
    }

    public long totalCommission() {
        return item.commissionOn(totalCharge());
    }

    public long insuranceFee() {
        if (!isInsured()) return 0;
        if (!isInsurable()) return 0;
        long fee = (long) Math.ceil(totalCharge() * 1.0 / 100.0);
        return Math.max(fee, 20);
    }

    public boolean isDiscountable() {
        return item instanceof kenakata.catalog.StockedGood;
    }

    public void setInsured() {
        if (!isInsurable()) {
            throw new IllegalArgumentException("This item cannot be insured");
        }
        this.insured = true;
    }

    public boolean isInsured() { return insured; }

    @Override
    public boolean hasWeight() { return item.hasWeight(); }

    @Override
    public long weightInGrams() {
        return item.hasWeight() ? item.weightInGrams() * quantity : 0;
    }

    @Override
    public boolean isColdChain() { return item.isColdChain(); }

    @Override
    public boolean isInsurable() { return item.isInsurable(); }

    @Override
    public boolean isReturnable() { return item.isReturnable(); }

    @Override
    public int returnWindowInDays() { return item.returnWindowsInDays(); }
}
