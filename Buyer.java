package Assignment02;

import java.util.ArrayList;

public class Buyer extends User implements Favorite {

    private final ArrayList<Listing> favorites;

    public Buyer(String name, String email) {
        super(name, email);
        favorites = new ArrayList<>(); // dynamic storage
    }

    @Override
    public void addFavorite(Listing l) {
        favorites.add(l);
    }

    public void viewFavorites() {
        for (Listing l : favorites) {
            l.display();
        }
    }

    @Override
    public void performRole() {
        System.out.println("Buyer browsing listings...");
    }

    @Override
    public void display() {
        System.out.println("Buyer: " + name + " (" + email + ")");
    }
}
