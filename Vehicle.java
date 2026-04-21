package Assignment02;

public abstract class Vehicle extends SystemEntity {

    protected String brand;
    protected int year;

    // INNER CLASS (composition)
    public static class Engine {
        int horsepower;

        Engine(int hp) {
            this.horsepower = hp;
        }
    }

    protected Engine engine;

    public Vehicle(String brand, int year, int hp) {
        this.brand = brand;
        this.year = year;
        this.engine = new Engine(hp);
    }

    public abstract double calculatePrice();
}
