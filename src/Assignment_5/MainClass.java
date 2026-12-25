package Assignment_5;


public class MainClass {
    public static class Main{
    public static void main(String[] args) {
        Movie_Ticket movie1 = new Movie_Ticket("Adventure", 100, 3);
        Movie_Ticket movie2 = new Movie_Ticket("Comedy", 80, 2);
        movie1.displayInfo();
        movie2.displayInfo();
        Wallet wallet = new Wallet();
        System.out.println("Deposit 50: "+ wallet.deposit(50));
        System.out.println("Withdraw 30: "+wallet.withdraw(30));
        System.out.println("Withdraw 200: "+wallet.withdraw(200));
        System.out.println("Deposit -10: "+wallet.deposit(-10));
        System.out.println("Withdraw 0: "+wallet.withdraw(0));
        System.out.println("Balance: "+ wallet.getBalance());
        Car car = new Car("Toyota", 4);
        Bicycle bicycle = new Bicycle("Giant", 7);
        car.displayInfo();
        bicycle.displayInfo();
    }
    }

    }

