package project1;

public class Fleet {
    private static final int CAPACITY = 4; //initial capacity
    private static final int NOT_FOUND = -1;
    private Vehicle[] fleet;
    private int size; //current number of vehicles in the fleet

    /**
     * Fleet consrtcutor that creates a new fleet object
     */
    public Fleet() {
        fleet = new Vehicle[CAPACITY];
        size = 0;
    }

    /**
     * FInds the vehicle in the fleet
     * @param vehicle the given vehicle
     * @return the index of the vehicle; returns -1 if not found
     */
    private int find(Vehicle vehicle) {

        for (int i = 0; i < size; i++) {
            if (fleet[i].equals(vehicle)) {
                return i;
            }
        }
        return NOT_FOUND;
    }

    /**
     * Resizes the array by 4 when the array is full
     */
    private void grow() {
        // Create a new array larger by 4 and copy elements
        Vehicle[] grow = new Vehicle[size + 4];
        for (int i = 0; i < size; i++) {
            grow[i] = fleet[i];
        }

        fleet = grow;
    }

    /**
     * Checks if the array is full
     * @return true if the array is full; return false otherwise
     */
    private boolean isFull() {
        return size == fleet.length;
    }

    /**
     * Checks if the array is empty
     * @return true if size is 0; return false otherwise
     */
    public boolean isEmpty() {
        return size == 0;
    }


    /**
     * Add a vehicle to the fleet
     * @param vehicle the vehicle being added
     */
    public void add(Vehicle vehicle) {
        if (isFull()) {
            grow();
        }
        fleet[size++] = vehicle;
    }

    /**
     * Removes a vehicle from the fleet
     * @param vehicle the vehicle being removed
     */
    public void remove(Vehicle vehicle) {
        //Index holding removed vehicle gets filled with the last element
        int index = find(vehicle);
        if (index != NOT_FOUND) {
            fleet[index] = fleet[size - 1];
            fleet[size - 1] = null;
            size--;
        }
    }

    /**
     * Checks to see if the fleet contains the given vehicle
     * @param vehicle the given vehicle
     * @return true if the vehicle is in the fleet; return false otherwise
     */
    public boolean contains(Vehicle vehicle) {
        return find(vehicle) != NOT_FOUND;
    }

    /**
     * Sorts the fleet by make, and date obtained using insertion sort
     */
    private void sort() {
        for (int i = 1; i < size; i++) {
            Vehicle key = fleet[i];
            int j = i - 1;

            while (j >= 0 && fleet[j].compareTo(key) > 0) {
                fleet[j + 1] = fleet[j];
                j--;
            }
            fleet[j + 1] = key;
        }
    }

    /**
     * Prints the fleet ordered by make and date obtained.
     */
    public void printByMake() {
        if (isEmpty()) {
            System.out.println("There is no vehicle in the fleet.");
            return;
        }
        sort();
        System.out.println("*List of vehicles in the fleet, ordered by make and date obtained.");
        for (int i = 0; i < size; i++) {
            System.out.println(fleet[i]);
        }
        System.out.println("*end of list.\n");
    }

    /**
     * Gets the size of the fleet.
     * @return size of the fleet.
     */
    public int getSize() {
        return size;
    }

    /**
     * Get the vehicle by the plate of the vehicle
     * @param plate the given plate.
     * @return vehicle if the plate is in the fleet; return null otherwise
     */
    public Vehicle getVehicleByPlate(String plate) {
        if (plate == null) return null;

        for (int i = 0; i < size; i++) {
            if (fleet[i].getPlate().equals(plate)) {
                return fleet[i];
            }
        }
        return null;
    }

}

