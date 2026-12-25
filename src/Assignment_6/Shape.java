package Assignment_6;

abstract class Shape {
    private String name;
    public abstract int area();
    Shape(String name){
        this.name = name;

    }
    public void showArea(){
        System.out.println(name + ": " + area());

    }
}
