package project1;

import java.util.Calendar;

/**
 * Represents a date with year, month, and day int.
 * Provides methods to validate dates, check for leap years,
 * and compare dates.
 *
 * @author Christian Sanchez
 */
public class Date implements Comparable<Date> {
    private int year;
    private int month;
    private int day;

    public static final int QUADRENNIAL = 4;
    public static final int CENTENNIAL = 100;
    public static final int QUATERCENTENNIAL = 400;
    public static final int MIN_YEAR =1900;
    public static final int MAX_YEAR =9999;
    public static final int MIN_MONTH = 1;
    public static final int MAX_MONTH = 12;
    public static final int MIN_DAY = 1;
    public static final int MAX_DAY = 31;
    public static final int MAX_DURATION_DAYS = 6;
    public static final int THREE_MONTHS = 3;

    /**
     * Constructs a new Date with year, month, and day.
     *
     * @param year the year of the date
     * @param month the month of the date
     * @param day the day of the date
     */
    public Date(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }

    /**
     * Checks if the year is a leap year.
     * A leap year is divisible by 4, not by 100 unless divisible by 400.
     *
     * @param year the year to check
     * @return true if the year is a leap year, false otherwise
     */
    public boolean isLeap(int year){
        return year % QUADRENNIAL == 0 && year % CENTENNIAL != 0 || year % QUATERCENTENNIAL == 0;
    }


    /**
     * Checks if this date represents a valid calendar date.
     * Validates year, month, and day ranges to see if they are possible
     *
     * @return true if the date is valid, false otherwise
     */
    public boolean isValid() {
        // Year must be between 1000-9999
        if (year < MIN_YEAR || year > MAX_YEAR) return false;
        if (month < MIN_MONTH || month > MAX_MONTH) return false;
        if (day < MIN_DAY || day > MAX_DAY) return false;

        if (month == 2) {
            if (isLeap(year)) return day <= 29;
            else return day <= 28;
        }
        if (month == 4 || month == 6 || month == 9 || month == 11) return day <= 30;

        return true;
    }


    /**
     * Compares this date with another object.
     * Two date objects are equal if they have the same year, month, and day.
     *
     * @param obj the object to compare date with
     * @return true if the dates are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Date other = (Date) obj;
        return year == (other.year) && month == (other.month) && day == (other.day);
    }

    /**
     * Returns a string in MM/DD/YYYY format.
     *
     * @return string of the date
     */
    @Override
    public String toString() {
        return month + "/" + day + "/" + year;
    }

    /**
     * Compares this date with another date.
     * Comparison is done first by year, then month, then day.
     *
     * @param other the other date to compare to
     * @return negative if this date is earlier, positive if later, zero if equal
     */
    @Override
    public int compareTo(Date other) {
        if (this.year != other.year) {
            return Integer.compare(this.year, other.year);
        }

        if (this.month != other.month) {
            return Integer.compare(this.month, other.month);
        }

        return Integer.compare(this.day, other.day);
    }

    /**
     * Gets today's date using the libary Calendar.
     *
     * @return a Date object representing today's date
     */
    public static Date getToday() {
        Calendar today = Calendar.getInstance();
        int year = today.get(Calendar.YEAR);
        int month = today.get(Calendar.MONTH) + 1;
        int day = today.get(Calendar.DAY_OF_MONTH);

        return new Date(year, month, day);
    }

    /**
     * Checks if this date is today or in the future.
     *
     * @return true if this date is today or future, false if in the past
     */
    public boolean isTodayOrFuture() {
        return this.compareTo(getToday()) >= 0;
    }

    /**
     * Checks if this date is within three months from today.
     *
     * @return true if this date is within three months from today, false otherwise
     */
    public boolean getThreeMonths() {
        Calendar today = Calendar.getInstance();
        today.add(Calendar.MONTH, THREE_MONTHS);
        int year = today.get(Calendar.YEAR);
        int month = today.get(Calendar.MONTH) +1;
        int day = today.get(Calendar.DAY_OF_MONTH);
        Date threeMonths = new Date(year, month, day);

        return this.compareTo(threeMonths) <= 0;
    }

    /**
     * Checks if the duration between this date and the end date.
     * Valid duration is 0-6 days
     *
     * @param end the end date of the duration
     * @return true if duration is valid 0-6 days, false otherwise
     */
    public boolean getDuration(Date end) {
        // Calculate days between dates
        Calendar startCal = Calendar.getInstance();
        startCal.set(this.year, this.month-1, this.day);

        Calendar endCal = Calendar.getInstance();
        endCal.set(end.year, end.month-1, end.day);

        long diffInMillis = endCal.getTimeInMillis() - startCal.getTimeInMillis();
        long diffInDays = diffInMillis / (24 * 60 * 60 * 1000);
        
        return diffInDays >= 0 && diffInDays <= MAX_DURATION_DAYS;
    }

    /**
     * Main method for the Date class functionality.
     * Tests the isValid() method.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        System.out.println("Testing project1.Date Class");

        Date d1 = new Date(1897, 1, 13); //invalid year
        Date d2 = new Date(2021, 29, 2); //non-leap year
        Date d3 = new Date(2016, 0, 24); //invalid month
        Date d4 = new Date(2017, 9, 31); //invalid days for september
        Date d5 = new Date(2025, 1, 31); //valid days for january
        Date d6 = new Date(2012, 2, 29); //valid days for leap year

        System.out.println(d1 + " " + d1.isValid());
        System.out.println(d2 + " " + d2.isValid());
        System.out.println(d3 + " " + d3.isValid());
        System.out.println(d4 + " " + d4.isValid());
        System.out.println(d5 + " " + d5.isValid());
        System.out.println(d6 + " " + d6.isValid());

    }
}
