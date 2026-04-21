package Assignment02;

public class Car extends Vehicle {

    public Car(String brand, int year, int hp, int doors) {
        super(brand, year, hp);
    }

    @Override
    public double calculatePrice() {
        return 10000 + (engine.horsepower * 10);
    }

    @Override
    public void display() {
        System.out.println("Car: " + brand + " " + year);
    }
}
