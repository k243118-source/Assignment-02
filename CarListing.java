package Assignment02;

public class CarListing extends Listing {

    private final double price;

    public CarListing(Vehicle v, double price) {
        super(v);
        this.price = price;
    }

    @Override
    public void display() {
        System.out.println("Car Listing Price: " + price +
                " Approved: " + approved);
    }
}
