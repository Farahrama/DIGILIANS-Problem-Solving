package Assignment_5;

public class Wallet {
     private int balance = 100;
    public int getBalance(){
        return balance;
    }
    public boolean deposit(int amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        } else{
            return false;
        }
    }
    public boolean withdraw(int amount){
        if (amount > 0 && amount <= balance){
            balance -= amount;
            return true;
        }
        else{
            return false;
        }

    }
}
