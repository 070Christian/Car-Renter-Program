package project1;

public class TripList {
    private Node last; //the reference to the last node of the linked list.

    /**
     * Adds the trip to the list.
     * @param trip the trip that is being added
     */
    public void add(Trip trip) {
        Node newNode = new Node(trip);
        // First node
        if (last == null) {
            last = newNode;
            last.next = last;
            return;
        }

        Node current = last.next;
        Node prev = last;

        // Find where to enter newNode according to ending date
        do {
            if (trip.getBooking().getEnd().compareTo(current.info.getBooking().getEnd()) < 0) {
                break;
            }
            prev = current;
            current = current.next;
        } while (current != last.next);

        // Insert newNode
        newNode.next = current;
        prev.next = newNode;

        // If inserted after last update
        if (prev == last) {
            last = newNode;
        }
    }

    /**
     * Prints the list ordered by ending date.
     */
    public void print() {
        if (last == null) {
            System.out.println("There is no archived trips.");
            return;
        }
        System.out.println("*List of completed trips ordered by ending date.");
        Node current = last.next;
        do {
            System.out.println(current.info);
            current = current.next;
        } while (current != last.next);
        System.out.println("*end of list.\n");
    }


}
