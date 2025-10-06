package project1;

public class Trip {
    private Booking booking;
    private int beginMileage;
    private int endMileage;

    /**
     * Trip constructor to create a new Trip
     * @param booking the given booking
     * @param beginMileage the mileage before the trip.
     * @param endMileage the mileage at the end of the trip
     */
    public Trip(Booking booking, int beginMileage, int endMileage) {
        this.booking = booking;
        this.beginMileage = beginMileage;
        this.endMileage = endMileage;
    }

    /**
     * Get the booking of the trip
     * @return booking of the trip
     */
    public Booking getBooking() {
        return booking;
    }

    /**
     * Get the mileage at the beginning
     * @return beginMileage the starting mileage
     */
    public int getBeginMileage() {
        return beginMileage;
    }

    /**
     * Get the mileage at the end
     * @return endMileage the ending mileage
     */
    public int getEndMileage() {
        return endMileage;
    }

    /**
     * Checks if this trip is equal to another trip
     * @param obj   the reference object with which to compare.
     * @return true if the trips are equal; return false otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Trip) {
            Trip trip = (Trip) obj;
            return this.booking.equals(trip.booking);
        }
        return false;
    }

    /**
     * String representation of the trip.
     * @return string representation.
     */
    @Override
    public String toString() {
        return booking.getVehicle().getPlate() + " " + booking.getBegin() + " ~ " + booking.getEnd() + " original mileage: " + beginMileage + " current mileage: " + endMileage + " mileage used: " + (endMileage - beginMileage);

    }
}
