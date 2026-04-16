package Users;

import Vehicle.Vehicle;


public class Customers {
    public String customerID;
    public String customerName;
    public long driversLicenseNumber;
    public Vehicle[] RentedVehicles = new Vehicle[5];
    public int vehiclesRented;

    public Customers(String customerID, String customerName, long driversLicenseNumber) {
        this.customerID = customerID;
        this.customerName = customerName;
        this.driversLicenseNumber = driversLicenseNumber;
        vehiclesRented = 0;
    }

    //Getters and setters

    public String getCustomerID() {
        return customerID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public long getDriversLicenseNumber() {
        return driversLicenseNumber;
    }

    public void setDriversLicenseNumber(long driversLicenseNumber) {
        this.driversLicenseNumber = driversLicenseNumber;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    //manipulate array for renting a vehicle

    public boolean rentVehicle(Vehicle vehicle) {
        if(!vehicle.getAvailabilityStatus()) {
            System.out.println("Vehicle is not available for this customer");
            return false;
        }
        if(vehiclesRented >= RentedVehicles.length){
            System.out.println("Customer cannot rent more vehicles");
            return false;
        }
        RentedVehicles[vehiclesRented] = vehicle;
        vehiclesRented++;

        vehicle.rentVehicle();
        System.out.println("Customer rent successfully");
        return true;
    }

    public boolean returnVehicle(String vehicleID) {
       for(int i = 0; i < vehiclesRented; i++){
           if (RentedVehicles[i].getVehicleID().equals(vehicleID)) {
               RentedVehicles[i].returnVehicle();
               for(int j = i; j < vehiclesRented - 1; j++){
                   RentedVehicles[j] = RentedVehicles[j + 1];
               }
               RentedVehicles[vehiclesRented - 1] = null;
               vehiclesRented--;

               System.out.println("Vehicle returned successfully");
               return true;
           }
       }
        System.out.println("Vehicle cannot be found");
       return false;
    }

    public void displayRentedVehicles(){
        System.out.println("Customer : " + customerName);
        for(int i = 0; i < vehiclesRented; i++){
            RentedVehicles[i].displayVehicle();
            System.out.println("--------------------------");
        }
    }
}