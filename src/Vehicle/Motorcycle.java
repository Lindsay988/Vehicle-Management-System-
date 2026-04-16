package Vehicle;

public class Motorcycle extends Vehicle {
    public double baseRentalRate = 75.00;
    public int engineCapacity;

    public Motorcycle(String vehicleID, String brand, String model, double baseRentalRate, boolean availabilityStatus) {
        super(vehicleID, brand, model, baseRentalRate, availabilityStatus);
        this.baseRentalRate = baseRentalRate;
        this.engineCapacity = engineCapacity;
    }


    @Override
    public double calculateRentalCost(int days) {
        double rent;
        rent = baseRentalRate * days;
        return rent;
    }
}
