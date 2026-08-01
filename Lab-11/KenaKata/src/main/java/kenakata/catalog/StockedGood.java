package kenakata.catalog;

public abstract class StockedGood extends CatalogItem{
    public long weightInGrams;
    private static final int RETURN_WINDOW=7;

    public StockedGood(String sku, String title, long unitPrice, int stock,
                       Seller seller, long weightInGrams){
        super (sku, title, unitPrice,stock, seller);
        if (weightInGrams<=0){
            throw new IllegalArgumentException("must cannot be less than 1");
        }
        this.weightInGrams=weightInGrams;
    }
    @Override
    public long unitVat(){
        return(long) Math.ceil(unitCharge() *7.5/100.0);
    }
    @Override
    public long commissionOn(long amount){
        return (amount * 8)/100;
    }
    @Override
    public boolean hasWeight(){
       return true;
    }
    @Override
    public long weightInGrams(){
        return weightInGrams;
    }
    @Override
    public boolean isInsurable(){
        return true;
    }
    @Override
    public boolean isReturnable(){
        return true;
    }
    @Override
    public int returnWindowsInDays(){
        return RETURN_WINDOW;
    }
}
