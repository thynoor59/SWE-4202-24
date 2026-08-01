package kenakata.exceptions;

public class CouponRejectedException extends CheckOutException{
    public CouponRejectedException(String message){
        super(message);
    }
}
