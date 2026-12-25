package Assignment_6;

public class Square extends Shape{
    private int side;
    Square(String name, int side){
        super(name);
        this.side = side;
    }
    @Override
    public int area(){
        return (side * side);
    }


}
