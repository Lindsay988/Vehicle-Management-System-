package Services;

import Users.Customers;
import Vehicle.Vehicle;

public class RentalService {
    Vehicle[] vehicles;
    Customers[] customer;
    public int vehicleCount;
    public int customerCount;

    public RentalService() {
        vehicles = new Vehicle[20];
        customer = new Customers[20];
        vehicleCount = 0;
        customerCount = 0;
    }

    public boolean addVehicle(Vehicle vehicle) {
        if(vehicleCount >= vehicles.length){
            System.out.println("Cannot add more vehicles");
            return false;
        }
        vehicles[vehicleCount++] = vehicle;
        return true;
    }

    public boolean registerCustomer(Customers customers) {
        if(customerCount >= customer.length){
            System.out.println("Cannot register more customers");
            return false;
        }
        customer[customerCount++] = customers;
        return true;
    }

    public Vehicle findVehicleByID(String vehicleID) {
        for(int i = 0; i < vehicles.length; i++){
            if(vehicles[i].getVehicleID().equals(vehicleID)){
                return vehicles[i];
            }
        }
        return null;
    }

    public Customers findCustomersByID(String customerID){
        for(int i = 0; i < customer.length; i++){
            if (customer[i].getCustomerID().equals(customerID)) {
                return customer[i];
            }
        }
        return null;
    }

    public void viewAllAvailableVehicles(){
        System.out.println("Vehicles available for rent : ");
        for(int i = 0; i < vehicleCount; i++){
                vehicles[i].displayVehicle();
                System.out.println("------------------------");
            }
        }

    }


