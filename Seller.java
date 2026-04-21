package Assignment02;

import java.util.ArrayList;

public class Seller extends User {

    private final ArrayList<Listing> listings;

    public Seller(String name, String email) {
        super(name, email);
        listings = new ArrayList<>();
    }

    public void addListing(Listing l) {
        listings.add(l);
    }

    public void removeListing(Listing l) {
        listings.remove(l);
    }

    @Override
    public void performRole() {
        System.out.println("Seller managing listings...");
    }

    @Override
    public void display() {
        System.out.println("Seller: " + name);
    }

    public void viewListings() {
        for (Listing l : listings) {
            l.display();
        }
    }
}
