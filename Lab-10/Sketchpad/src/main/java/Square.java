public class Square extends Rectangle{
    public Square(double side){
        super(side, side);
        if (side<=0){
            throw new IllegalArgumentException("side must be a positive number");
        }
    }

    @Override
    public void setWidth(double side){
        this.width=side;
        this.height=side;
    }
    @Override
    public void setHeight(double side){
        this.width=side;
        this.height=side;
    }
    @Override
    public String description(){
        return "Square " + width + " x " + height;
    }

}
