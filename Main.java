package Assignment02;

public class Main {

    public static void main(String[] args) {

        Buyer b = new Buyer("Ali", "ali@email.com");
        Seller s = new Seller("Ahmed", "ahmed@email.com");
        Admin a = new Admin("Admin", "admin@email.com");

        Car car = new Car("Toyota", 2020, 150, 4);
        CarListing listing = new CarListing(car, 20000);

        s.addListing(listing);
        s.viewListings();
        a.approve(listing);
        b.addFavorite(listing);

        b.viewFavorites();

        class SearchHelper {
            void searchByPrice(double p) {
                System.out.println("Search result found at price: " + p);
            }
        }

        SearchHelper sh = new SearchHelper();
        sh.searchByPrice(20000);

        Runnable r = new Runnable() {
            public void run() {
                System.out.println("Anonymous class running...");
            }
        };
        r.run();

        MyLogger.Log.info("System Running");
    }
}
