package kenakata.exceptions;

public class OutOfStockExceptions extends CheckoutException {
    public OutOfStockExceptions(String message){
        super(message);
    }
}
