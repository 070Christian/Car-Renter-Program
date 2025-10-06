package project1;

public class Booking {
    private Date begin;
    private Date end;
    private Renter renter; //project1.Employee is a enum class
    private Vehicle vehicle;
    private double totalCost;

    /**
     * Booking constructor to create a new Booking object
     * @param begin the beginning date of the booking
     * @param end the ending date of the booking
     * @param employee the employee making the booking
     * @param vehicle the vehicle of the booking
     */
    
    public Booking(Date begin, Date end, Renter renter, Vehicle vehicle) {
        this.begin = begin;
        this.end = end;
        this.renter = renter;
        this.vehicle = vehicle;
        this.totalCost = calculateTotalCost();
    }

    private double calculateTotalCost() {
        long days = calculateDuration();
        return days * vehicle.getMake().getDailyRate();
    }
    
    private long calculateDuration() {
        return 1; 
    }
    /**
     * Get the beginning date
     * @return begin the beginning date
     */
    public Date getBegin() {
        return begin;
    }

    /**
     * Get the ending date
     * @return end the ending date
     */
    public Date getEnd() {
        return end;
    }

    /**
     * Get the employee
     * @return employee the employee making the booking
     */
    public Renter getRenter() {
        return renter;
    }

    /**
     * Get the vehicle
     * @return vehicle the vehicle for the booking
     */
    public Vehicle getVehicle() {
        return vehicle;
    }

    /**
     * Checks if this booking is equal to another booking
     * @param obj   the reference object with which to compare.
     * @return true if they are equal; return false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Booking) {
            Booking booking = (Booking) obj;
            return this.begin.equals(booking.begin) && this.end.equals(booking.end) && this.vehicle.equals(booking.vehicle);
        }
        return false;
    }

    /**
     * Returns a string representation of the booking
     * @return string representation
     */
    @Override
    public String toString() {
        return vehicle.getPlate() + ":" + vehicle.getMake() + " " + 
               vehicle.getMake().getModel() + ":" + vehicle.getObtained() + 
               " [mileage:" + vehicle.getMileage() + "]" + 
               " [beginning " + begin + " ending " + end + ":" + renter + "]" +
               " [Total: $" + String.format("%.2f", totalCost) + "]";
    }
}
