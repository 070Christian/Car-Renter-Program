package project1;

import java.util.Scanner;
import java.util.StringTokenizer;

public class Frontend {
    private Fleet fleet;
    private Reservation reservation;
    private TripList tripList;

    /**
     * Default constructor initializes the fleet, reservation, and trip list components.
     */
    public Frontend() {
        fleet = new Fleet();
        reservation = new Reservation();
        tripList = new TripList();

    }

    /**
     * Main run method that processes user commands
     * Reads input until "Q" command is entered.
     */
    public void run() {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Vehicle Management System is running.\n");

        while (true) {
            String input = scanner.nextLine();

            if (input == null || input.trim().isEmpty()) {
                continue;
            }

            input = input.trim();

            if (input.equals("Q")) {
                break;
            }

            processCommand(input);

        }

        System.out.println("\nVehicle Management System is terminated.");
        scanner.close();
    }

    /**
     * Processes commands by parsing and delegating to appropriate handler methods.
     *
     * @param input command input from terminal
     */
    private void processCommand(String input) {
        StringTokenizer tokens = new StringTokenizer(input);

        if (!tokens.hasMoreTokens()) return;

        String command = tokens.nextToken();

        switch (command) {
            case "A":
                processAddVehicle(tokens);
                break;
            case "B":
                processBooking(tokens);
                break;
            case "C":
                processCancel(tokens);
                break;
            case "D":
                deleteVehicle(tokens);
                break;
            case "R":
                returnVehicle(tokens);
                break;
            case "PF":
                fleet.printByMake();
                break;
            case "PR":
                reservation.printByPlate();
                break;
            case "PD":
                reservation.printByDept();
                break;
            case "PT":
                tripList.print();
                break;
            default:
                System.out.println(command + " - invalid command!");
                break;
        }

    }

    /**
     * Processes the return vehicle command R.
     *
     * @param tokens tokenized command input
     */
    private void returnVehicle(StringTokenizer tokens) {
        if (tokens.countTokens() < 3) {
            return;
        }

        String dateString = tokens.nextToken();
        String plate = tokens.nextToken();
        String mileageString = tokens.nextToken();

        Date endDate = parseDate(dateString);
        if (endDate == null) return;

        Vehicle returnVehicle = fleet.getVehicleByPlate(plate);
        if (returnVehicle == null) {
            System.out.println(plate + " is not in the fleet.");
            return;
        }

        if (!validateReturn(returnVehicle, endDate, dateString, mileageString)) return;

        processVehicleReturn(returnVehicle, endDate, mileageString);
    }

    /**
     * Validates all return vehicle conditions.
     *
     * @param vehicle the vehicle to return
     * @param endDate the ending date of the booking
     * @param dateString string representation of the date
     * @param mileageString string representation of the mileage
     * @return true if all validations pass, false otherwise
     */
    private boolean validateReturn(Vehicle vehicle, Date endDate, String dateString, String mileageString) {
        if (!validateBooking(vehicle, endDate, dateString)) return false;
        return validateMileage(vehicle, mileageString);
    }

    /**
     * Validates booking existence and return order.
     *
     * @param vehicle the vehicle being returned
     * @param endDate the ending date of the booking
     * @param dateString string representation of the date
     * @return true if booking validation passes, false otherwise
     */
    private boolean validateBooking(Vehicle vehicle, Date endDate, String dateString) {
        Booking targetBooking = reservation.findBookingByEndDate(vehicle, endDate);
        if (targetBooking == null) {
            System.out.println(vehicle.getPlate() + " booked with ending date " + dateString + " - cannot find the booking.");
            return false;
        }

        Booking earliestBooking = reservation.getEarliestEndBooking(vehicle);
        if (earliestBooking == null || !earliestBooking.equals(targetBooking)) {
            System.out.println(vehicle.getPlate() + " booked with ending date " + dateString + " - returning not in order of ending date.");
            return false;
        }

        return true;
    }

    /**
     * Validates mileage input for vehicle return.
     *
     * @param vehicle the vehicle being returned
     * @param mileageString string representation of the mileage
     * @return true if mileage validation passes, false otherwise
     */
    private boolean validateMileage(Vehicle vehicle, String mileageString) {
        int newMileage;
        try {
            newMileage = Integer.parseInt(mileageString);
        } catch (NumberFormatException e) {
            System.out.println(mileageString + " - invalid mileage.");
            return false;
        }

        if (newMileage < 1) {
            System.out.println(newMileage + " - invalid mileage.");
            return false;
        }

        int currentMileage = vehicle.getMileage();
        if (newMileage <= currentMileage) {
            System.out.println("Invalid mileage - current mileage: " + currentMileage + " entered mileage: " + newMileage);
            return false;
        }

        return true;
    }

    /**
     * Processes the vehicle return and creates a completed trip.
     *
     * @param vehicle the vehicle being returned
     * @param endDate the ending date of the booking
     * @param mileageString string representation of the new mileage
     */
    private void processVehicleReturn(Vehicle vehicle, Date endDate, String mileageString) {
        Booking targetBooking = reservation.findBookingByEndDate(vehicle, endDate);
        int newMileage = Integer.parseInt(mileageString);
        int currentMileage = vehicle.getMileage();

        vehicle.setMileage(newMileage);
        reservation.remove(targetBooking);

        Trip completedTrip = new Trip(targetBooking, currentMileage, newMileage);
        tripList.add(completedTrip);
        System.out.println("Trip completed: " + completedTrip);
    }

    /**
     * Processes the delete vehicle command D.
     *
     * @param tokens tokenized command input
     */
    private void deleteVehicle(StringTokenizer tokens) {
        if (tokens.countTokens() < 1) {
            System.out.println("not enough parameters!");
            return;
        }

        String plate = tokens.nextToken();
        Vehicle deleteVehicle = new Vehicle(plate);

        if(!fleet.contains(deleteVehicle)){
            System.out.println(plate + " is not in the fleet.");
            return;
        }

        Vehicle actualVehicle = fleet.getVehicleByPlate(plate);

        if (reservation.hasBooking(actualVehicle)) {
            System.out.println(plate + " - has existing bookings; cannot be removed.");
        } else {
            fleet.remove(deleteVehicle);
            System.out.println(actualVehicle + " has been removed from the fleet.");
        }

    }

    /**
     * Parses a date string into a Date object.
     *
     * @param dateString the date string in MM/DD/YYYY format
     * @return Date object if valid, null otherwise
     */
    private Date parseDate(String dateString) {
        String[] dateParts = dateString.split("/");
        if (dateParts.length != 3) {
            System.out.println(dateString + " - invalid calendar date.");
            return null;
        }

        try {
            int month = Integer.parseInt(dateParts[0]);
            int day = Integer.parseInt(dateParts[1]);
            int year = Integer.parseInt(dateParts[2]);
            Date date = new Date(year, month, day);
            return date;
        } catch (NumberFormatException e) {
            System.out.println(dateString + " - invalid calender date.");
            return null;
        }
    }

    /**
     * Processes the add vehicle command (A).
     *
     * @param tokens tokenized command input
     */
    private void processAddVehicle(StringTokenizer tokens) {
        if (tokens.countTokens() < 4) {
            System.out.println("not enough parameters!");
            return;
        }
        String plate = tokens.nextToken();
        String dateString = tokens.nextToken();
        String makeString = tokens.nextToken();
        String mileageString = tokens.nextToken();

        Date obtainedDate = parseDate(dateString);

        if (obtainedDate == null) return;
        // Validate all inputs first
        if (!validateVehicleInputs(plate, dateString, obtainedDate, makeString, mileageString)) {
            return;
        }

        // All validations passed, create and add the vehicle
        createAndAddVehicle(plate, dateString, makeString, mileageString);
    }

    /**
     * Validates all input parameters for adding a vehicle.
     *
     * @param plate license plate number
     * @param dateString string representation of obtained date
     * @param obtainedDate parsed obtained date
     * @param makeString string representation of vehicle make
     * @param mileageString string representation of mileage
     * @return true if all validations pass, false otherwise
     */
    private boolean validateVehicleInputs(String plate, String dateString, Date obtainedDate, String makeString, String mileageString) {
        //  1. The date obtained should be a valid calendar date.
        if (!obtainedDate.isValid()) {
            System.out.println(dateString + " - invalid calendar date.");
            return false;
        }

        // 2. The date obtained should not be today or a future date.
        if (obtainedDate.isTodayOrFuture()) {
            System.out.println(dateString + " - is today or a future date.");
            return false;
        }

        // 3. The make should be one of the four makes that the system manages.
        try {
            Make.valueOf(makeString.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println(makeString + " - invalid make.");
            return false;
        }

        // 4. The mileage should not be 0 or negative.
        try {
            int mileage = Integer.parseInt(mileageString);
            if (mileage <= 0) {
                System.out.println(mileageString + " - invalid mileage.");
                return false;
            }
        } catch (NumberFormatException e) {
            System.out.println(mileageString + " - invalid mileage.");
            return false;
        }

        // 5. The vehicle being added should not be in the fleet already.
        Vehicle newVehicle = new Vehicle(plate);
        if (fleet.contains(newVehicle)) {
            System.out.println(plate + " is already in the fleet.");
            return false;
        }

        return true;
    }

    /**
     * Creates and adds a vehicle to the fleet after validation.
     *
     * @param plate license plate number
     * @param dateString string representation of obtained date
     * @param makeString string representation of vehicle make
     * @param mileageString string representation of mileage
     */
    private void createAndAddVehicle(String plate, String dateString, String makeString, String mileageString) {
        Date obtainedDate = parseDate(dateString);
        Make makeEnum = Make.valueOf(makeString.toUpperCase());
        int mileage = Integer.parseInt(mileageString);

        Vehicle newVehicle = new Vehicle(plate);
        newVehicle.setObtained(obtainedDate);
        newVehicle.setMake(makeEnum);
        newVehicle.setMileage(mileage);

        fleet.add(newVehicle);
        System.out.println(newVehicle + " has been added to the fleet.");
    }

    /**
     * Processes the booking command B
     *
     * @param tokens tokenized command input
     */
    private void processBooking(StringTokenizer tokens) {
        // ... existing date validation ...
        
        // Renter validation instead of employee
        String renterId = tokens.nextToken();
        String renterName = tokens.nextToken();
        String licenseNumber = tokens.nextToken();
        
        Renter renter = new Renter(renterId, renterName, licenseNumber, "", "");
        
        // Check renter conflicts instead of employee conflicts
        if (reservation.renterHasConflict(renter, begin, end)) {
            System.out.println(renterName + " - has an existing booking conflicting with the beginning date " + begin);
            return;
        }
        
        // Create booking
        Booking booking = new Booking(begin, end, renter, newVehicle);
        reservation.add(booking);
        System.out.println("Booking confirmed: " + booking);
    }
    /**
     * Validates date parameters for booking.
     *
     * @param beginString string representation of begin date
     * @param begin parsed begin date
     * @param endString string representation of end date
     * @param end parsed end date
     * @param today today's date
     * @return true if date validations pass, false otherwise
     */
    private boolean validateDate(String beginString, Date begin, String endString, Date end, Date today) {
        if (begin == null || !begin.isValid()) {
            System.out.println(beginString + " - beginning date is not a valid calendar date.");
            return false;
        }

        if (end == null || !end.isValid()) {
            System.out.println(endString + " - ending date is not a valid calendar date.");
            return false;
        }

        if (begin.compareTo(today) < 0) {
            System.out.println(beginString + " - beginning date is not today or a future date.");
            return false;
        }

        if (!begin.getThreeMonths()) {
            System.out.println(beginString + " - beginning date beyond 3 months.");
            return false;
        }

        if (end.compareTo(begin) < 0) {
            System.out.println(endString + " - ending date must be equal or after the beginning date " + begin);
            return false;
        }

        if (!begin.getDuration(end)) {
            System.out.println(beginString + " ~ " + endString + " - duration more than a week.");
            return false;
        }
        return true;
    }

    /**
     * Validates vehicle availability for booking.
     *
     * @param newVehicle the vehicle to book
     * @param plateString string representation of license plate
     * @param begin begin date of booking
     * @param end end date of booking
     * @return true if vehicle is available, false otherwise
     */
    private boolean validateVehicleAvailability(Vehicle newVehicle, String plateString, Date begin, Date end) {

        if (!reservation.isVehicleAvailable(newVehicle, begin, end)) {
            System.out.println(plateString + " - booking with " + begin + " ~ " + end + " not available.");
            return false;
        }
        return true;
    }

    /**
     * Validates employee eligibility and checks for booking conflicts.
     *
     * @param empString string representation of employee
     * @param begin begin date of booking
     * @param end end date of booking
     * @return Employee object if valid, null otherwise
     */
    private Renter validateEmployee(String empString, Date begin, Date end) {
        Renter emp;

        try {
            emp = Renter.valueOf(empString.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println(empString + " - not an eligible employee to book.");
            return null;
        }

        if (reservation.employeeHasConflict(emp, begin, end)) {
            System.out.println(emp + " - has an existing booking conflicting with the beginning date " + begin);
            return null;
        }
        return emp;
    }

    /**
     * Processes the cancel booking command C
     *
     * @param tokens tokenized command input
     */
    private void processCancel(StringTokenizer tokens) {
        if (tokens.countTokens() < 3) {
            System.out.println("not enough parameters.");
            return;
        }

        String beginString = tokens.nextToken();
        String endString = tokens.nextToken();
        String plate = tokens.nextToken();

        Date begin = parseDate(beginString);
        Date end = parseDate(endString);

        Vehicle vehicle = fleet.getVehicleByPlate(plate);

        if (vehicle == null || begin == null || end == null) return;

        Booking[] bookings = reservation.getBooking();

        for (Booking booking : bookings) {
            if (booking == null) continue;

            if (booking.getVehicle().equals(vehicle) && booking.getBegin().equals(begin) && booking.getEnd().equals(end)) {
                reservation.remove(booking);
                System.out.println(vehicle.getPlate() + ":" + begin + " ~ " + end + " has been canceled.");
                return;
            }
        }
        System.out.println(vehicle.getPlate() + ":" + begin + " ~ " + end + " - cannot find the booking.");
    }
}
