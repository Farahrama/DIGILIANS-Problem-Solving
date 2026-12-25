package Assignment_5;

public class Car extends Vehicle{
    private int doors;
    Car(String brand, int doors){
        super(brand);
        this.doors = doors;

    }
    @Override
    public void displayInfo(){
      super.displayInfo();
      System.out.println("Doors: " +doors);
  }

}
