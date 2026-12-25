package Assignment_6;

public class Rectangle extends Shape{
    private int width;
    private int height;
    Rectangle(String name, int width, int height){
        super(name);
        this.width = width;
        this.height = height;

    }
    @Override
    public int area() {
        return (width*height);
    }
}
