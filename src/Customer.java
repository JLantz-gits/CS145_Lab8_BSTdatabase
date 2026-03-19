public class Customer {

    // Declare variables that represent basic Costco members.
    private int customerID;
    private String firstName;
    private String lastName;
    private String phoneNumber;

    // Constructor method to initialize Customer object.
    public Customer(int customerID, String firstName, String lastName, String phoneNumber) {
        this.customerID = customerID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
    }

    // Getter methods for customer information.
    public int getCustomerID() {
        return customerID;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Setter methods for Customer variables from user input.
    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    // Method to give a uniform format output when called.
    public String toString() {
        return "ID: " + customerID + " \nName: " + firstName + " " + lastName +
                " \nNumber: " + phoneNumber;
    }

    // Method to give a uniform format output when called.
    public String toTraversalString() {
        return "ID: " + customerID + ", " + firstName + " " + lastName + ", " + phoneNumber;
    }
}
