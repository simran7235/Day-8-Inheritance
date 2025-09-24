class Vehicle {
    String model;
    int maxSpeed;
    Vehicle(String model, int maxSpeed) {
        this.model = model;
        this.maxSpeed = maxSpeed;
    }

    void displayInfo() {
        System.out.println("Model: " + model + ", Max Speed: " + maxSpeed + " km/h");
    }
}
interface Refuelable {
    void refuel();
}
class ElectricVehicle extends Vehicle {
    int batteryCapacity;

    ElectricVehicle(String model, int maxSpeed, int batteryCapacity) {
        super(model, maxSpeed);
        this.batteryCapacity = batteryCapacity;
    }

    void charge() {
        System.out.println(model + " is charging with battery capacity: " + batteryCapacity + " kWh.");
    }
}
class PetrolVehicle extends Vehicle implements Refuelable {
    int fuelTankCapacity;

    PetrolVehicle(String model, int maxSpeed, int fuelTankCapacity) {
        super(model, maxSpeed);
        this.fuelTankCapacity = fuelTankCapacity;
    }
    @Override
    public void refuel() {
        System.out.println(model + " is refueling with tank capacity: " + fuelTankCapacity + " liters.");
    }
}
public class VehicleSystem {
    public static void main(String[] args) {
        ElectricVehicle ev = new ElectricVehicle("Tesla Model 3", 220, 75);
        PetrolVehicle pv = new PetrolVehicle("Honda City", 180, 40);
        System.out.println("---- Electric Vehicle ----");
        ev.displayInfo();
        ev.charge();
        System.out.println("\n---- Petrol Vehicle ----");
        pv.displayInfo();
        pv.refuel();
    }
}
