package Vehicle;

public abstract class Vehicle {
    private String vehicleID;
    private String brand;
    private String model;
    private double baseRentalRate;
    private boolean availabilityStatus;//rented/availabe



    public Vehicle(String vehicleID, String brand, String model, double baseRentalRate, boolean availabilityStatus) {
        this.vehicleID = vehicleID;
        this.brand = brand;
        this.model = model;
        this.baseRentalRate = baseRentalRate;
        this.availabilityStatus = availabilityStatus;
    }

    public String getVehicleID() {
        return vehicleID;
    }
    public String getBrand() {
        return brand;
    }
    public String getModel() {
        return model;
    }
    public double getBaseRentalRate() {
        return baseRentalRate;
    }
    public boolean getAvailabilityStatus() {
        return availabilityStatus;
    }

    private void setVehicleID(String vehicleID) {
        this.vehicleID = vehicleID;
    }
    private void setBrand(String brand) {
        this.brand = brand;
    }
    private void setModel(String model) {
        this.model = model;
    }
    private void setBaseRentalRate(double baseRentalRate) {
        this.baseRentalRate = baseRentalRate;
    }
    private void setAvailabilityStatus(boolean availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }
    //methods
    public abstract double calculateRentalCost(int days);

    public String getAvailabilityText(){
        if(availabilityStatus){
            return "Available";
        }else{
            return "Rented";
        }
    }


    public void rentVehicle(){
         if(availabilityStatus){
             availabilityStatus = false;
             System.out.println("Vehicle " + getVehicleID() + " is rented.");
         }else{
             System.out.println("Vehicle " + getVehicleID() + " is not available.");
         }
    }
    public void returnVehicle(){
        if(!availabilityStatus){
            availabilityStatus = true;
            System.out.println("Vehicle " + getVehicleID() + " is available.");
        }else{
            System.out.println("Vehicle " + getVehicleID() + " was not rented.");
        }
    }

    public void displayVehicle(){
        System.out.println("Vehicle ID : " + getVehicleID());
        System.out.println("Vehicle Brand : " + getBrand());
        System.out.println("Vehicle Model : " + getModel());
        System.out.println("Vehicle Rental Rate : " + getBaseRentalRate());
        System.out.println("Vehicle Availability Status : " + getAvailabilityText());

    }

}
