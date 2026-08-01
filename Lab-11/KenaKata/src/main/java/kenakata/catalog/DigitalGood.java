package kenakata.catalog;

public abstract class DigitalGood extends CatalogItem{
    public DigitalGood(String sku, String title, long unitPrice, int stock, Seller seller){
        super(sku, title,unitPrice, stock, seller);
    }

    @Override
    public long unitVat(){
        return(long)Math.ceil(unitVat()* 5.0/100.0);
    }

    @Override
    public long commissionOn(long amount){
        return (amount*20)/100;
    }
}
