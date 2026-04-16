package Vehicle;


import Interfaces.Insurable;

public class Truck extends Vehicle implements Insurable {
    public double loadCapacity;
    public double insuranceCost = 100.00;
    public double baseRentalRate = 150.00;

    public Truck(String vehicleID, String brand, String model, double baseRentalRate, boolean availabilityStatus, double loadCapacity) {
        super(vehicleID, brand, model, baseRentalRate, availabilityStatus);
        this.loadCapacity = loadCapacity;
    }
    @Override
    public double calculateInsuranceCost(int days) {
        double insurance;
        insurance = insuranceCost * days;
        return insurance;
    }


    @Override
    public double calculateRentalCost(int days) {
        double rent;
        rent = (baseRentalRate * days) + calculateInsuranceCost(days);
        return rent;
    }
}
