package Rental;
import java.util.Scanner;

import Services.RentalService;
import Users.Customers;
import Users.PremiumCustomers;
import Vehicle.Car;
import Vehicle.Vehicle;
import Vehicle.Motorcycle;
import Vehicle.Truck;

public class VMSMain {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        RentalService rs = new RentalService();
        //Vehicles for the array
        // ================= CARS =================
        rs.addVehicle(new Car("C001", "Toyota", "Corolla", 100, true, 4, 50));
        rs.addVehicle(new Car("C002", "Honda", "Civic", 150, true, 4, 50));
        rs.addVehicle(new Car("C003", "Ford", "Focus", 100, true, 4, 50));
        rs.addVehicle(new Car("C004", "BMW", "320i", 100, true, 4, 50));
        rs.addVehicle(new Car("C005", "Mercedes", "C200", 100, true, 4, 50));
        rs.addVehicle(new Car("C006", "Hyundai", "Elantra", 100, true, 4, 50));
        rs.addVehicle(new Car("C007", "Kia", "Rio", 100, true, 4, 50));

// ================= MOTORCYCLES =================
        rs.addVehicle(new Motorcycle("M001", "Yamaha", "R6", 75, true));
        rs.addVehicle(new Motorcycle("M002", "Honda", "CBR600", 75, true));
        rs.addVehicle(new Motorcycle("M003", "Suzuki", "GSX-R750", 75, true));
        rs.addVehicle(new Motorcycle("M004", "Kawasaki", "Ninja 650", 75, true));
        rs.addVehicle(new Motorcycle("M005", "Ducati", "Panigale", 75, true));
        rs.addVehicle(new Motorcycle("M006", "BMW", "S1000RR", 75, true));
        rs.addVehicle(new Motorcycle("M007", "KTM", "RC 390", 75, true));

// ================= TRUCKS =================
        rs.addVehicle(new Truck("T001", "Volvo", "FH16", 150, true, 20));
        rs.addVehicle(new Truck("T002", "Scania", "R500", 150, true, 18));
        rs.addVehicle(new Truck("T003", "MAN", "TGX", 150, true, 15));
        rs.addVehicle(new Truck("T004", "Mercedes", "Actros", 150, true, 17));
        rs.addVehicle(new Truck("T005", "Isuzu", "FTR", 150, true, 12));
        rs.addVehicle(new Truck("T006", "Hino", "700", 150, true, 14));
        //=========================CUSTOMERS=====================
        rs.registerCustomer(new Customers("C001","Justin Bieber", 98569856));
        rs.registerCustomer(new Customers("C002","Chris Brown", 98765432));

        int choice;
        do {
            System.out.println("====================================");
            System.out.println("Welcome to Rental Management System");
            System.out.println("Choose an option:");
            System.out.println("1. Register a new Customer");
            System.out.println("2. View Available vehicles");
            System.out.println("3. Rent a vehicle");
            System.out.println("4. Return a vehicle");
            System.out.println("5. Exit Rental Management System");
            System.out.println("==================================");

            choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("There are already 2 customers in the system, but you can add more");
                    System.out.println("Their customer ID's are C001 and C002 respectively so please make a new customer ID");

                    System.out.println("Enter Customer ID (C00x , where x is another number):");
                    String customerID = scan.nextLine();
                    System.out.println("Enter Customer Name:");
                    String customerName = scan.nextLine();
                    System.out.println("Enter Customer Liscence number: ");
                    long customerLiscenceNumber = scan.nextLong();
                    scan.nextLine();
                    System.out.println("Is the customer premium? (yes or no)");
                    String isPremium = scan.nextLine();
                    if(isPremium.equalsIgnoreCase("yes")){
                        rs.registerCustomer(new PremiumCustomers(customerID, customerName,customerLiscenceNumber));
                    }else{
                        rs.registerCustomer(new Customers(customerID, customerName, customerLiscenceNumber));
                    }
                    System.out.println("Customer has been successfully registered!");
                    break;
                    case 2:
                        System.out.println("All Available cars are :");
                        System.out.println("-----------------------------");
                        rs.viewAllAvailableVehicles();
                        break;
                        case 3:
                            System.out.println("Enter customer ID: ");
                            String customersID = scan.nextLine();
                            System.out.println("Enter vehicle ID:");
                            String vehicleID = scan.nextLine();
                            System.out.println("Enter the number of days: ");
                            int days = scan.nextInt();
                            scan.nextLine();
                            Customers customers = rs.findCustomersByID(customersID);
                            Vehicle vehicle = rs.findVehicleByID(vehicleID);
                            if(vehicle != null && customers != null){
                                if(customers.rentVehicle(vehicle)){
                                    double cost = vehicle.calculateRentalCost(days);
                                    if(customers instanceof PremiumCustomers){
                                        cost = ((PremiumCustomers) customers).applyDiscount(cost);
                                    }
                                    System.out.println("Rental cost : R " + cost);
                                }
                                else{
                                    System.out.println("Customer or Vehicle not found!");
                                }
                            }
                            break;
                            case 4:
                                System.out.println("Enter customer ID: ");
                                String cusID = scan.nextLine();
                                System.out.println("Enter vehicle ID: ");
                                String VehicleID = scan.nextLine();

                                Customers customer = rs.findCustomersByID(cusID);

                                if(customer != null){
                                    customer.returnVehicle(VehicleID);
                                }else{
                                    System.out.println("Customer not found!");
                                }
                                break;
                                case 5:
                                    System.out.println("====================");
                                    System.out.println("Exiting system...");
                                    System.out.println("====================");
                                    break;
                                    default:
                                        System.out.println("Invalid choice!");

            }

        }while (choice != 5);
        scan.close();
    }
}
