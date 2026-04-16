package Users;

import Interfaces.Discountable;

public class PremiumCustomers extends Customers implements Discountable {
   public double totalAmount;

    public PremiumCustomers(String customerID, String customerName, long driversLicenseNumber) {
        super(customerID, customerName, driversLicenseNumber);
        this.totalAmount = totalAmount;
    }

    public double applyDiscount(double totalAmount) {
        return totalAmount - 0.1 * totalAmount;
    }
}
