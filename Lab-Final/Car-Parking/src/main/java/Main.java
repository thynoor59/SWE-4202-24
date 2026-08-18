import java.util.Scanner;
class ParkingException extends Exception{
    public ParkingException(String message){
        super(message);
    }
}

class VehicleNotFoundException extends ParkingException{
    public VehicleNotFoundException(String message){
        super(message);
    }
}

class ParkingFullException extends ParkingException{
    public ParkingFullException(String message){
        super(message);
    }
}

class EmptyPlateException extends ParkingException{
    public EmptyPlateException(String message){
        super(message);
    }
}

interface DiscountScheme{
    int apply(int bill);
}

class NoDiscount implements DiscountScheme{
    @Override
    public int apply(int bill){
        return bill;
    }
}


public class Main {
    public static void main(String[] args){

    }
}