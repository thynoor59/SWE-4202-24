package kenakata.exceptions;

public class ReturnNotAllowedException extends CheckOutException{
    public ReturnNotAllowedException(String message){
        super(message);
    }
}
