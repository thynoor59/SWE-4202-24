public class Rectangle extends Shape {
    protected double width;
    protected double height;

    public Rectangle(double width, double height) {
        if(width<=0||height<=0)

        {
            throw new IllegalArgumentException("width or height mus be positive")
        }
        this.width=width;
        this.height=height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public String description() {
        return "Rectangle " + width + " x " + height;
    }

    @Override
    public void draw(Canvas canvas) throws ShapeDrawException {
        if (width > canvas.getMaxWidth() || height > canvas.getMaxHeight()) {
            throw new ShapeTooLargeException("Rectangle too large for canvas.");
        }
        if (width < 1 || height < 1) {
            throw new ShapeTooSmallException("Rectangle too small to draw.");
        }
        canvas.paintRectangle(width, height);
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public void setHeight(double height) {
        this.height = height;
    }


}
