package project1;

public class Reservation {
    private Booking[] booking;
    private int size;
    private static final int NOT_FOUND = -1;
    private static final int CAPACITY = 4;

    /**
     * Reservation constructor that creates a new reservation object with a booking array
     */
    public Reservation() {
        booking = new Booking[CAPACITY];
        size = 0;
    }

    /**
     * Finds the booking in the booking array
     * @param booking the booking being searched for.
     * @return the index of the booking if found; return -1 otherwise
     */
    private int find(Booking booking) {
        for (int i = 0; i < size; i++) {
            if (this.booking[i].equals(booking)) {
                return i;

            }
        }
        return NOT_FOUND;
    }

    /**
     * Resizes the booking array by + 4 if it the array is full.
     */
    private void grow() { //resize the array
        Booking[] newBooking = new Booking[size + 4];
        for (int i = 0; i < size; i++) {
            newBooking[i] = booking[i];
        }

        booking = newBooking;
    }

    /**
     * Adds a new booking to the booking array.
     * @param booking the booking being added
     */
    public void add(Booking booking) { //add to end of array
        if (size == this.booking.length) {
            grow();
        }
        this.booking[size++] = booking;
    }

    /**
     * Removes the booking from the booking array
     * @param booking the bookng that should be removed.
     */
    public void remove(Booking booking) {
        int removeIndex = find(booking);
        if (removeIndex != NOT_FOUND) {
            // Replace the element to remove with the last element
            this.booking[removeIndex] = this.booking[size - 1];
            this.booking[size - 1] = null;
            size--;
        }
    }

    /**
     * Checks to see if the given booking is in the array.
     * @param booking the booking that is being searched for
     * @return true if the booking is found; return false otherwise.
     */
    public boolean contains(Booking booking) {
        return find(booking) != NOT_FOUND;
    }

    /**
     * Sorts the array by plate.
     */
    private void sortByPlate() {
        // Proper insertion sort - start from index 1
        for (int i = 1; i < size; i++) {
            Booking current = booking[i];
            int j = i - 1;

            // Move elements that should come after current, one position ahead
            while (j >= 0 && compareByPlate(current, booking[j])) {
                booking[j + 1] = booking[j];
                j--;
            }
            booking[j + 1] = current;
        }
    }

    /**
     * Compares bookings by plate and if they are equal, compares by beginning date.
     * @param booking1 the first booking.
     * @param booking2 the second booking.
     * @return true if booking1 < booking2; return false otherwise.
     */
    private boolean compareByPlate(Booking booking1, Booking booking2) {
        int plateCompare = booking1.getVehicle().getPlate().compareTo(booking2.getVehicle().getPlate());

        if (plateCompare < 0) {
            return true;
        } else if (plateCompare > 0) {
            return false;
        }

        return booking1.getBegin().compareTo(booking2.getBegin()) < 0;
    }

    /**
     * Prints the array, ordered by plate then beginning date.
     */
    public void printByPlate() {
        if (size == 0) {
            System.out.println("There is no booking record.");
            return;
        }
        sortByPlate();
        System.out.println("*List of reservations ordered by license plate number and beginning date.");
        for (int i = 0; i < size; i++) {
            System.out.println(booking[i]);
        }
        System.out.println("*end of list.\n");
    }

    /**
     * Compares bookings by department then employee
     * @param booking1 the first booking
     * @param booking2 the second booking
     * @return true if booking1 < booking2; return false otherwise.
     */
    private boolean compareByRenter(Booking booking1, Booking booking2) {
        return booking1.getRenter().getName().compareTo(booking2.getRenter().getName()) < 0;
    }

    private void exch(int i, int j) {
        Booking swap = booking[i];
        booking[i] = booking[j];
        booking[j] = swap;
    }

    /**
     * Sorts the array by department, then employee.
     */
    private void sortByDept() {
        // Proper insertion sort implementation
        for (int i = 1; i < size; i++) {
            Booking current = booking[i];
            int j = i - 1;

            // Move elements that should come after current, one position ahead
            while (j >= 0 && compareByDept(current, booking[j])) {
                booking[j + 1] = booking[j];
                j--;
            }
            booking[j + 1] = current;
        }
    }

    /**
     * Prints the booking array ordered by department then by employee.
     */
    public void printByDept() {
        if (size == 0) {
            System.out.println("There is no booking record.");
            return;
        }
        sortByDept();
        System.out.println("*List of reservations ordered by department and employee.");
        Department currentDept = null;
        for (int i = 0; i < size; i++) {
            Department dept = booking[i].getEmployee().getDept();
            if (!dept.equals(currentDept)) {
                currentDept = dept;
                System.out.println("--" + formatDepartmentName(currentDept) + "--");
            }
            System.out.println(booking[i]);
        }
        System.out.println("*end of list.\n");
    }

    /**
     * Formats the department names
     * @param dept the given department
     * @return result the string representation of the departments.
     */
    private String formatDepartmentName(Department dept) {
        String name = dept.name().toLowerCase().replace("_", " ");
        String[] words = name.split("\\s+");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            if (i > 0) {
                result += " ";
            }

            String word = words[i];
            if (!word.isEmpty()) {
                // Don't capitalize "and" unless it's the first word
                if (i == 0 || !word.equals("and")) {
                    result += Character.toUpperCase(word.charAt(0)) + word.substring(1);
                } else {
                    result += word;
                }
            }
        }

        return result;
    }

    /**
     * Checks to see if the vehicle is available for the dates specified.
     * @param vehicle the vehicle being requested for the booking.
     * @param begin the beginning date.
     * @param end the ending date.
     * @return true if the vehicle is available; return false otherwise.
     */
    public boolean isVehicleAvailable(Vehicle vehicle, Date begin, Date end) {
        for (int i = 0; i < size; i++) {
            Booking b = booking[i];
            if (b != null && b.getVehicle().equals(vehicle)) {
                // Check for overlap: new booking begins before existing ends AND new booking ends after existing begins
                if (!(end.compareTo(b.getBegin()) < 0 || begin.compareTo(b.getEnd()) > 0)) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Checks to see if the employee has a conflict with the dates specified.
     * @param employee the given employee making the booking.
     * @param begin the beginning date.
     * @param end the ending date.
     * @return true if the employee has a conflict; return false otherwise.
     */
    public boolean renterHasConflict(Renter renter, Date begin, Date end) {
        for (Booking b : booking) {
            if (b == null) continue;

            if (b.getRenter().equals(renter)) {
                Date ogBegin = b.getBegin();
                Date ogEnd = b.getEnd();
                if (begin.compareTo(ogEnd) <= 0 && end.compareTo(ogBegin) >= 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Gets the booking array
     * @return booking the booking array
     */
    public Booking[] getBooking() {
        return booking;
    }

    /**
     * Checks to see if the vehicle has a booking.
     * @param vehicle the given vehicle.
     * @return true if the vehicle has a booking; return false otherwise.
     */
    public boolean hasBooking(Vehicle vehicle) {
        for (int i = 0; i < size; i++) {
            if (booking[i].getVehicle().equals(vehicle)) {
                return true;
            }
        }
        return false;
    }

    /**
     * FInds the booking of the vehicle by the ending date.
     * @param vehicle the given vehicle.
     * @param endDate the ending date.
     * @return the booking if it is found; return null otherwise.
     */
    public Booking findBookingByEndDate(Vehicle vehicle, Date endDate) {
        for (int i = 0; i < size; i++) {
            Booking b = booking[i];
            if (b != null && b.getVehicle().equals(vehicle) && b.getEnd().equals(endDate)) {
                return b;
            }
        }
        return null;
    }

    /**
     * Gets the earliest booking of the given vehicle.
     * @param vehicle the given vehicle.
     * @return the earliest booking of the vehicle; return null otherwise.
     */
    public Booking getEarliestEndBooking(Vehicle vehicle) {
        Booking earliest = null;
        for (int i = 0; i < size; i++) {
            Booking b = booking[i];
            if (b != null && b.getVehicle().equals(vehicle)) {
                if (earliest == null || b.getEnd().compareTo(earliest.getEnd()) < 0) {
                    earliest = b;
                }
            }
        }
        return earliest;
    }
}
