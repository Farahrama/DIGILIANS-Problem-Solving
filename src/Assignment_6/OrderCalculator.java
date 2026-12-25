package Assignment_6;

public class OrderCalculator {
    int total(int price, int quantity){
        return(price* quantity);

    }
    int total(int price, int quantity, int deliveryFee){
        return((price*quantity)+deliveryFee);

    }
}
