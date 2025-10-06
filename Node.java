package project1;

public class Node {
    Trip info;
    Node next;

    /**
     * Creates a new Node containing the given Trip.
     * @param trip the Trip to store in this node.
     */
    public Node(Trip trip) {
        this.info = trip;
        this.next = null;
    }
}
