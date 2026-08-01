package kenakata.exceptions;

public class PaymentDeclinedException extends CheckOutException {
    public PaymentDeclinedException(String message){
        super (message);
    }
}
