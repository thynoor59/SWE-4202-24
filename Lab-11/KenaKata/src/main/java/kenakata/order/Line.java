package kenakata.order;

public abstract class Line implements Chargeable {
    private boolean returned;

    public Line() {
        this.returned = false;
    }

    public abstract String label();
    public abstract long quantity();
    public abstract long totalCharge();
    public abstract long totalVat();

    public abstract boolean hasWeight();
    public abstract long weightInGrams();
    public abstract boolean isColdChain();
    public abstract boolean isInsurable();
    public abstract boolean isReturnable();
    public abstract int returnWindowInDays();

    public boolean isReturned() { return returned; }
    public void markReturned() { returned = true; }

    @Override
    public long unitCharge() {
        return quantity() > 0 ? totalCharge() / quantity() : 0;
    }

    @Override
    public long unitVat() {
        return quantity() > 0 ? totalVat() / quantity() : 0;
    }
}