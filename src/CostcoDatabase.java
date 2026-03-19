import java.util.Scanner;

public class CostcoDatabase {

    public static void main(String args[]) {

        CustomerBST database = new CustomerBST();
        Scanner scanner = new Scanner(System.in);
        // Silently preload customers into database upon startup.
        loadSampleData(database);

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("\nEnter choice from following menu options (1-8): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid choice. Enter a number between 1-8");
                scanner.next();
                continue;
            }
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\nADD NEW CUSTOMER");
                    System.out.println("Enter Customer ID (4 digits): ");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid input. Enter a number between 4 digits");
                        System.out.print("Enter Customer ID (4 digits): ");
                        scanner.next();
                    }

                    int newID = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Enter Customer first name: ");
                    String firstName = scanner.nextLine().trim();
                    System.out.println("Enter Customer last name: ");
                    String lastName = scanner.nextLine().trim();
                    System.out.println("Enter Customer phone number: ");
                    String phoneNumber = scanner.nextLine().trim();

                    database.add(new Customer(newID, firstName, lastName, phoneNumber));
                    break;

                case 2:
                    System.out.println("\nREMOVE EXISTING CUSTOMER");
                    System.out.println("Enter Customer ID (4 digits): ");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid input. Enter a number between 4 digits");
                        System.out.print("Enter Customer ID (4 digits): ");
                        scanner.next();
                    }

                    int removeID = scanner.nextInt();
                    scanner.nextLine();
                    database.remove(removeID);
                    break;

                case 3:
                    System.out.println("SEARCH FOR CUSTOMER BY CUSTOMER ID");
                    System.out.println("Enter Customer ID (4 digits): ");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid input. Enter a number between 4 digits");
                        System.out.print("Enter Customer ID (4 digits): ");
                        scanner.next();
                    }

                    int searchID = scanner.nextInt();
                    scanner.nextLine();

                    Customer result = database.search(searchID);
                    if (result != null) {
                        System.out.println("\nCustomer " + result.toString());
                    }
                    else {
                        System.out.println("Customer with ID " + searchID + " not found");
                    }
                    break;

                case 4:
                    // Method to display in-order traversal through BST.
                    database.inOrderTraversal();
                    break;

                case 5:
                    // Method to display pre-order traversal through BST.
                    database.preOrderTraversal();
                    break;

                case 6:
                    // Method to display post-order traversal through BST.
                    database.postOrderTraversal();
                    break;

                case 7:
                    // Method to simply display total customers in database(BST).
                    System.out.println("Total Customers found in database: " +
                            database.size());
                    break;

                case 8:
                    // Method to end menu operations and terminate program.
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Enter a number between 1-8");
                    break;
            }
        }
        scanner.close();
    }

    // Sample customers to prefill tree with customers.
    public static void loadSampleData(CustomerBST database) {
        System.out.println("Loading Costco membership data...");
        database.addSilent(new Customer(1050, "Madison", "Baker",
                "***-***-0865"));
        database.addSilent(new Customer(1070, "James", "Johnson",
                "***-***-4962"));
        database.addSilent(new Customer(1020, "Brandon", "Brown",
                "***-***-4662"));
        database.addSilent(new Customer(1030, "Edgar", "Lopez",
                "***-***-8775"));
        database.addSilent(new Customer(1000, "Jarid", "Foster",
                "***-***-3059"));
        database.addSilent(new Customer(1080, "David","Jimenez",
                "***-***-3019"));
        database.addSilent(new Customer(1100, "Rachel", "Kennedy",
                "***-***-3944"));
        database.addSilent(new Customer(1040, "Carlos", "Alvarez",
                "***-***-2294"));
        database.addSilent(new Customer(1010, "Tyler", "Fox",
                "***-***-6650"));
        database.addSilent(new Customer(1090, "Michael", "Southern",
                "***-***-9835"));
        database.addSilent(new Customer(1060, "Megan", "Martinez",
                "***-***-3070"));
        System.out.println("\nCustomer membership data successfully loaded!");
    }
    // Method to print menu to user, allowing for clean UI in program.
    private static void printMenu() {
        System.out.println("\n==========MAIN MENU==========");
        System.out.println("1. Add Customer to Database");
        System.out.println("2. Remove Customer from Database");
        System.out.println("3. Search for Customers in Database by Membership ID");
        System.out.println("4. Display All Customers (In-Order)");
        System.out.println("5. Display All Customers (Pre-Order)");
        System.out.println("6. Display All Customers (Post-Order)");
        System.out.println("7. Tally total Customers in Database");
        System.out.println("8. Exit");
    }
}
