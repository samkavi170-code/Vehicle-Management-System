abstract class Vehicle {
    int seats;
    int tyres;
    String fuelType;

    Vehicle(int seats, int tyres, String fuelType) {
        this.seats = seats;
        this.tyres = tyres;
        this.fuelType = fuelType;
    }

    // Abstract method (so no "never used" warning)
    abstract void vehicleDetails();

    void start() {
        System.out.println("Vehicle is Starting");
    }

    void stop() {
        System.out.println("Vehicle is Stopping");
    }
}

class Car extends Vehicle {

    Car() {
        super(5, 4, "CNG");
    }

    @Override
    void vehicleDetails() {
        System.out.println("Car Details:");
        System.out.println("Seats: " + seats);
        System.out.println("Tyres: " + tyres);
        System.out.println("Fuel Type: " + fuelType);
    }

    @Override
    void start() {
        System.out.println("Car is Starting!");
    }

    @Override
    void stop() {
        System.out.println("Car is Stopping!");
    }
}

class Bike extends Vehicle {

    Bike() {
        super(2, 2, "Petrol");
    }

    @Override
    void vehicleDetails() {
        System.out.println("Bike Details:");
        System.out.println("Seats: " + seats);
        System.out.println("Tyres: " + tyres);
        System.out.println("Fuel Type: " + fuelType);
    }

    @Override
    void start() {
        System.out.println("Bike is Starting!");
    }

    @Override
    void stop() {
        System.out.println("Bike is Stopping!");
    }
}

public class VehicleManagement {
    public static void main(String[] args) {

        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        System.out.println("=== Car ===");
        v1.start();
        v1.vehicleDetails();
        v1.stop();

        System.out.println("\n=== Bike ===");
        v2.start();
        v2.vehicleDetails();
        v2.stop();
    }
}