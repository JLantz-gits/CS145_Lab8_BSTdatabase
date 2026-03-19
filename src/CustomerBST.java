// Actual Binary Search Tree implementation for Costco database.
/*
Controls all operations for BST within program:
  - Add, Remove, Search
  - Traversals (Pre-order, In-order, Post-order)
 */
public class CustomerBST {

    // Entry point to BST tree, every method starts at root and works downward.
    private BSTNode root;

    // Create empty BST, starts at null since database is empty before preloading.
    public CustomerBST() {
        this.root = null;
    }

    // Method to insert new customer into BST, position determined by CustomerID value.
    public void add(Customer customer) {
        // Variable to track size of tree before inserting new customers.
        int sizeBefore = size();
        // Attempt recursive insertion of customer starting from root.
        root = addRecursive(root, customer);
        // Loop to annotate whether insert was successful by tracking size of BST.
        if (size() > sizeBefore) {
            System.out.println("Customer " + customer.getCustomerID() +
                    " has been successfully added.");
        }
        // Duplicate customer entered, insertion fails, so size of BST didn't grow.
        else {
            System.out.println("Customer ID " + customer.getCustomerID() +
                    " already exists. Duplicate not added to database.");
        }
    }

    // Method to silently upload customers into database on startup, keeps terminal clean.
    public void addSilent(Customer customer) {
        root = addRecursive(root, customer);
    }

    // Method to recursively find an open empty spot and placing the new node there.
    private BSTNode addRecursive(BSTNode current, Customer customer) {
        if (current == null) {
            return new BSTNode(customer);
        }

        int newID = customer.getCustomerID();
        int currentID = current.customer.getCustomerID();

        if (newID < currentID) {
            // If new ID is smaller, recursively travel down left tree.
            current.left = addRecursive(current.left, customer);
        }
        else if (newID > currentID) {
            // If new ID is larger, recursively travel down right tree.
            current.right = addRecursive(current.right, customer);
        }
        // If new ID is a duplicate, return current as unchanged through add() size check.
        return current;
    }

    // Method to remove a customer node from BST by customer ID.
    public void remove(int customerID) {
        // Verify if customer exists prior to executing removal attempt.
        if (search(customerID) != null) {
            root = removeRecursive(root, customerID);
            System.out.println("Customer Removed Successfully");
        }
        else {
            System.out.println("Customer ID not found in databse, cannot remove.");
        }
    }

    // Method to recursively locate and remove targeted customer node from BST.
    private BSTNode removeRecursive(BSTNode current, int customerID) {
        // Base case where ID is not found in path, so value equals null.
        if (current == null) {
            return null;
        }
        if (customerID < current.customer.getCustomerID()) {
            // If target is smaller, traverse through left tree.
            current.left = removeRecursive(current.left, customerID);
        }
        else if (customerID > current.customer.getCustomerID()) {
            // If target is larger, traverse through right tree.
            current.right = removeRecursive(current.right, customerID);
        }
        else {
            // If no children, remove node and return null value to parent.
            if (current.left == null && current.right == null) {
                return null;
            }
            // If only child to the right, bypass node and connect parent directly.
            if (current.left == null) {
                return current.right;
            }
            // If only child to the left, bypass node and connect parent directly.
            if (current.right == null) {
                return current.left;
            }

            // Node exists with both children, find the in-order successor.
            BSTNode successor = findMinNode(current.right);
            // Overwrite current node with successor customer information.
            current.customer = successor.customer;
            // Delete successor from right subtree.
            current.right = removeRecursive(current.right, successor.customer.getCustomerID());
        }
        return current;
    }

    // Method to find node with the smallest customer ID within a subtree.
    private BSTNode findMinNode(BSTNode node) {
        // Keep traversing left until no more children exist to the left.
        while (node.left != null) {
            node = node.left;
        }
        // When left value is null, this is the minimum node.
        return node;
    }

    // Method to locate customer by ID when searched by user.
    public Customer search(int customerID) {
        return searchRecursive(root, customerID);
    }

    // Recursive search that traverses tree comparing target ID to other nodes.
    private Customer searchRecursive(BSTNode current, int customerID) {
        // Base case, customer ID doesn't exist.
        if (current == null) {
            return null;
        }

        int currentID = current.customer.getCustomerID();
        // Return target customer to user when called.
        if (customerID == currentID) {
            return current.customer;
        }
        else if (customerID < currentID) {
            return searchRecursive(current.left, customerID);
        }
        else {
            return searchRecursive(current.right, customerID);
        }
    }

    /*
     Method to display in-order traversal, starts at left subtree, then processes the
     current node, then ends at right subtree.
     */
    public void inOrderTraversal() {
        System.out.println("\n==========IN-ORDER TRAVERSAL==========");
        System.out.println("Order: Left -> Root -> Right\n");
        if (root == null) {
            System.out.println("Customer Database is empty.");
        }
        else {
            inOrderRecursive(root);
        }
    }
    // Recursive helper method to assist with in-order traversal.
    private void inOrderRecursive(BSTNode current) {
        if (current != null) {
            inOrderRecursive(current.left);
            System.out.println(current.customer.toTraversalString());
            inOrderRecursive(current.right);
        }
    }

    /*
    Method to display pre-order traversal, starts at current node(root)
    and then travels through both subtrees.
     */
    public void preOrderTraversal() {
        System.out.println("\n==========PRE-ORDER TRAVERSAL==========");
        System.out.println("Order: Root -> Left -> Right\n");
        if (root == null) {
            System.out.println("Customer Database is empty.");
        }
        else {
            preOrderRecursive(root);
        }
    }
    // Recursive helper method to assist with pre-order traversal.
    private void preOrderRecursive(BSTNode current) {
        if (current != null) {
            System.out.println(current.customer.toTraversalString());
            preOrderRecursive(current.left);
            preOrderRecursive(current.right);
        }
    }

    /*
    Method to display post-order traversal, starts by traversing through both
    subtrees before printing the root node last.
     */
    public void postOrderTraversal() {
        System.out.println("\n==========POST-ORDER TRAVERSAL==========");
        System.out.println("Order: Left -> Right -> Root\n");
        if (root == null) {
            System.out.println("Customer Database is empty.");
        }
        else {
            postOrderRecursive(root);
        }
    }
    // Recursive helper method to assist in post-order traversal.
    private void postOrderRecursive(BSTNode current) {
        if (current != null) {
            postOrderRecursive(current.left);
            postOrderRecursive(current.right);
            System.out.println(current.customer.toTraversalString());
        }
    }

    // Method to return size of BST based off number of customers.
    public int size() {
        return sizeRecursive(root);
    }
    // Recursive helper method to assist in BST traversal.
    private int sizeRecursive(BSTNode current) {
        if (current == null)
            return 0; return 1 + sizeRecursive(current.left) + sizeRecursive(current.right);
    }
}
