
public class Customer extends User {

    public Customer(String userID, String name) {
        super(userID, name);
    }

    public void displayCustomerInfo() {
        System.out.println("CUSTOMER INFORMATION");
        System.out.println("Customer ID: " + userID);
        System.out.println("Customer Name: " + name);
    }

}
