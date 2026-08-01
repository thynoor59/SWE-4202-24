package kenakata.catalog;

public abstract class FreshGood extends CatalogItem {
    private long weigghtInGrams;
    private static final int RETURN_WINDOW=2;

    public FreshGood(String sku, String title, long unitPrice, int stock, Seller seller){
        super(sku, title, unitPrice, stock, seller);

        if(weigghtInGrams<=0){
            throw new IllegalArgumentException("weight cannot be less than 0 bhai");
        }
        this.weigghtInGrams=weightInGrams();
    }

    @Override
    public long unitVat(){
        return 0;
    }

    @Override
    public long commissionOn(long amount){
        return (amount *5)/100;
    }

    @Override
    public boolean hasWeight(){
        return true;
    }

    @Override
    public long weightInGrams(){
        return weigghtInGrams;
    }
    @Override
    public boolean isColdChain(){
        return true;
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
