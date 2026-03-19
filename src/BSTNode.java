/*
Constructor to create node structure of Binary Search Tree.
Each node will contain a Customer object and reference it's immediate family members.
 */
public class BSTNode {
    // Customer data stored in this node.
    Customer customer;
    // Reference to the left child node.
    BSTNode left;
    // Reference to the right child node.
    BSTNode right;

    // Constructor method, creates new BST node that wraps Customer object.
    public BSTNode(Customer customer) {
        this.customer = customer;
        // Starts at null so Customer can be assigned later.
        this.left = null;
        // Starts at null so Customer can be assigned later.
        this.right = null;
    }
}
