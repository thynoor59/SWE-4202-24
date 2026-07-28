public class Circle extends Shape{
    private double radius;

    public Circle(double radius){
        if(radius<=0){
            throw new IllegalArgumentException("radious must be a positive number");
        }
        this.radius=radius;
    }
    @Override
    public double area(){
        return Math.PI * radius* radius;
    }
    @Override
    public String description(){
        return "circle with radius"+ radius;
    }
    @Override
    public void draw(Canvas canvas) throws ShapeDrawEception{
        if (radius> canvas.getMaxRadius()){
            throw new ShapeTooLargeException("circle too large for canvas");
        }
        if(radius <1){
            throw new
        }
    }
}
