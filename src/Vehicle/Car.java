package Vehicle;


import Interfaces.Insurable;

public class Car extends Vehicle implements Insurable{
    public int numberOfDoors;
    public String fuelType;
    public double insuranceCost;
    public double baseRentalRate = 100.00;

    public Car(String vehicleID, String brand, String model, double baseRentalRate, boolean availabilityStatus, int numberOfDoors
     ,double insuranceCost) {
        super(vehicleID, brand, model, baseRentalRate, availabilityStatus);
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
        this.insuranceCost = insuranceCost;
        this.baseRentalRate = baseRentalRate;
    }


    @Override
    public double calculateRentalCost(int days) {
        double rentalCost;
        rentalCost = (baseRentalRate * days) + calculateInsuranceCost(days);
        return rentalCost;
    }

    @Override
    public double calculateInsuranceCost(int days) {
        double insurance;
        insurance = insuranceCost * days;
        return insurance;
    }
}
