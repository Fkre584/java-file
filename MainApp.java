
class Vehicle {
    protected String brand; 
    private String model;

    public Vehicle(String brand, String model) {
        this.brand = brand; 
        this.model = model;
    }

    public String getModel() {
        return this.model;
    }

    public void startEngine() {
        System.out.println("The vehicle engine is starting...");
    }
    public final void showBrand() {
        System.out.println("Brand: " + this.brand);
    }
    public static void checkCategory() {
        System.out.println("Category: General Transportation");
    }
}
class Car extends Vehicle {
    int doorCount;

    public Car(String brand, String model, int doorCount) {
        super(brand, model); // super() Constructor Call
        this.doorCount = doorCount;
    }
    @Override
    public void startEngine() {
        super.startEngine(); 
        System.out.println("Car systems initialized.");
    }
}
final class ElectricCar extends Car {
    int batteryCapacity;

    public ElectricCar(String brand, String model, int doorCount, int batteryCapacity) {

        super(brand, model, doorCount);
        this.batteryCapacity = batteryCapacity;
    }
    public static void checkCategory() {
        System.out.println("Category: Eco-Friendly Electric Vehicle");
    }
}
class Truck extends Vehicle {
    public Truck(String brand, String model) {
        super(brand, model);
    }
}
public class MainApp {
    public static void main(String[] args) {
        ElectricCar myTesla = new ElectricCar("Tesla", "Model S", 4, 100);
        
        System.out.println("--- Testing Inheritance & Overriding ---");
        myTesla.startEngine(); 
        myTesla.showBrand();   
        System.out.println("Protected brand field: " + myTesla.brand);
        System.out.println("Private model field: " + myTesla.getModel());
        System.out.println("\n--- Testing Method Hiding ---");
        Vehicle.checkCategory();     
        ElectricCar.checkCategory(); 
    }
}