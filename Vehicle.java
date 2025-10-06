package project1;

/**
 * Represents the vehicle with attributes plate, date obtained, make, and mileage
 */
public class Vehicle implements Comparable<Vehicle> {
    private String plate; //license plate number
    private Date obtained; //project1.Date class described in the next page
    private Make make; //project1.Make is an enum class
    private int mileage; //current reading on the odometer

    /**
     * Vehicle constructor to create a new vehicle object.
     * @param plate the plate of the vehicle
     */
    public Vehicle(String plate) {
        this.plate = plate;
    }

    /**
     * Checks if this vehicle is equal to another vehicle.
     * @param obj   the reference object with which to compare.
     * @return true if the vehicles are equal; return false otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicle other = (Vehicle) obj;
        return plate.equals(other.plate);
    }

    /**
     * String representation of the vehicle.
     * @return string representation.
     */
    @Override
    public String toString() {
        return plate + ":" + make + " " + make.getModel() + ":" + obtained + 
               " [mileage:" + mileage + "]" + " [Rate: $" + make.getDailyRate() + "/day]";
    }

    /**
     * Compares this vehicle with another based on make and date obtained.
     * @param other the other vehicle
     * @return -1 if this vehicle is less, 0 if they are equal, 1 if this vehicle is greater.
     */
    @Override
    public int compareTo(Vehicle other) {
        int comparison = this.make.compareTo(other.make);
        if (comparison != 0) {
            return comparison;
        }

        return this.obtained.compareTo(other.obtained);
    }

    /**
     * Gets the plate of the vehicle.
     * @return plate
     */
    public String getPlate() {
        return plate;
    }

    /**
     * Sets the plate of the vehicle.
     * @param plate
     */
    public void setPlate(String plate) {
        this.plate = plate;
    }

    /**
     * Gets the date obtained of the vehicle.
     * @return obtained the date the vehicle was obtained.
     */
    public Date getObtained() {
        return obtained;
    }

    /**
     * Sets the date obtained of the vehicle.
     * @param obtained the date the vehicle was obtained.
     */
    public void setObtained(Date obtained) {
        this.obtained = obtained;
    }

    /**
     * Gets the make of the vehicle.
     * @return make of the vehicle.
     */
    public Make getMake() {
        return make;
    }

    /**
     * Sets the make of the vehicle.
     * @param make of the vehicle.
     */
    public void setMake(Make make) {
        this.make = make;
    }

    /**
     * Gets the mileage of the vehicle.
     * @return mileage of the vehicle
     */
    public int getMileage() {
        return mileage;
    }

    /**
     * Sets the mileage of the vehicle.
     * @param mileage of the vehicle.
     */
    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    /**
     * Testbed main to test the compareTo method
     * @param args
     */
    public static void main(String[] args) {
        System.out.println("Testing project1.Vehicle Class");

        Vehicle vehicle1a = new Vehicle("Vehicle1a");
        vehicle1a.setMake(Make.CHEVY);
        Date date1a = new Date(2017, 10, 13);
        vehicle1a.setObtained(date1a);

        Vehicle vehicle1b = new Vehicle("Vehicle1b");
        vehicle1b.setMake(Make.FORD);
        Date date1b = new Date(2022, 11, 24);
        vehicle1b.setObtained(date1b);

        System.out.println(vehicle1a + "compareTo " + vehicle1b + " " + vehicle1a.compareTo(vehicle1b)); //Chevy comes before Ford, so compareTo will return -1

        Vehicle vehicle2a = new Vehicle("Vehicle2a");
        vehicle2a.setMake(Make.CHEVY);
        Date date2a = new Date(2024, 11, 3);
        vehicle2a.setObtained(date2a);

        Vehicle vehicle2b = new Vehicle("Vehicle2b");
        vehicle2b.setMake(Make.CHEVY);
        Date date2b = new Date(2024, 11, 3);
        vehicle2b.setObtained(date2b);

        System.out.println(vehicle2a + "compareTo " + vehicle2b + " " + vehicle2a.compareTo(vehicle2b)); //Chevy and Chevy are equal, then both dates are equal, so compareTo returns 0

        Vehicle vehicle3a = new Vehicle("Vehicle3a");
        vehicle3a.setMake(Make.TOYOTA);
        Date date3a = new Date(2025, 9, 15);
        vehicle3a.setObtained(date3a);

        Vehicle vehicle3b = new Vehicle("Vehicle3b");
        vehicle3b.setMake(Make.HONDA);
        Date date3b = new Date(2025, 9, 15);
        vehicle3b.setObtained(date3b);

        System.out.println(vehicle3a + "compareTo " + vehicle3b + " " + vehicle3a.compareTo(vehicle3b)); //Toyota comes after Honda, so compareTo will return 1, dates are not compared
    }
}
