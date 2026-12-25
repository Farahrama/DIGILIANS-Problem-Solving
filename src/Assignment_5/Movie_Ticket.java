package Assignment_5;

public class Movie_Ticket {
    String movieName;
    int ticketPrice;
    int quantity;
    Movie_Ticket(String movieName, int ticketPrice, int quantity){
        this.movieName = movieName;
        this.ticketPrice = ticketPrice;
        this.quantity = quantity;
    }
    int calculateTotal(){
        return (ticketPrice * quantity);
    }
    void displayInfo(){
        System.out.println(movieName + ": "+ calculateTotal() +"EGP");
    }
}
