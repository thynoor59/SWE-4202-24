package kenakata.catalog;

import kenakata.exceptions.OutOfStockExceptions;
import kenakata.order.Chargeable;

public abstract class CatalogItem implements Chargeable {
    private String sku;
    private String title;
    private long unitPrice;
    private int stock;
    private Seller seller;

    public CatalogItem(String sku, String title,long unitPrice, int stock, Seller seller){
        if(sku==null|| sku.trim().isEmpty()){
            throw new IllegalArgumentException("sku cannot be null or empty bhai");
        }
        if(title==null || title.trim().isEmpty()){
            throw new IllegalArgumentException("tiltel cannot be empty or null bhai");
        }
        if(unitPrice<0){
            throw new IllegalArgumentException("price cannot be negative");
        }
        if(stock<0){
            throw new IllegalArgumentException("bhai stock cannot empty");
        }
        if(seller==null){
            throw new IllegalArgumentException("there must be a seller");
        }
        this.sku=sku;
        this.title=title;
        this.unitPrice=unitPrice;
        this.stock=stock;
        this.seller=seller;
    }
    public void reserve(int quantity)
        throws OutOfStockExceptions{
            if(quantity<0){
                throw new IllegalArgumentException("quantity cannot be less than zero bhai");
        }
            if (stock< quantity){
                throw new IllegalArgumentException("no available stock for"+ title);
    }
            stock-=quantity;
    }
    @Override
    public long unitCharge(){
        return unitPrice;
    }
    public abstract long unitvat();
    public abstract long commissionOn(long amount);

    public boolean hasWeight(){
        return false;
    }
    public long weightInGrams(){
        return 0;
    }
    public boolean isColdChain(){
        return false;
    }
    public boolean isInsurable(){
        return false;
    }
    public boolean isReturnable(){
        return false;
    }
    public int returnWindowsInDays(){
        return 0;
    }
    public long getUnitPrice(){
        return unitPrice;

    }
    public String getTitle(){
        return title;
    }
}

