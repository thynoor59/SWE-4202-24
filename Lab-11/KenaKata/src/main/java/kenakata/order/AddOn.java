package kenakata.order;

public abstract class AddOn extends Line {
    private long quantity;

    public AddOn() {
        this.quantity = 1;
    }

    @Override
    public long quantity() { return quantity; }

    @Override
    public boolean hasWeight() { return false; }

    @Override
    public long weightInGrams() { return 0; }

    @Override
    public boolean isColdChain() { return false; }

    @Override
    public boolean isInsurable() { return false; }

    @Override
    public boolean isReturnable() { return false; }

    @Override
    public int returnWindowInDays() { return 0; }
}
