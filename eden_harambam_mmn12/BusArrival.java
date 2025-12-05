/**
 * Represents a BusArrival. BusArrival is represented by its line number, arrival time, number Of passengers.
 *
 * @author Eden Harambam
 * @version 30/04/2025
 */
public class BusArrival
{
    // Declaration of variables
    private int _lineNumber;
    private Time1 _arrivalTime;
    private int _noOfPassengers;
    
    //finals
    private final int MIN_PASSENGERS = 0;
    private final int MAX_PASSENGERS = 70;
    private final int PASSENGER_NOT_IN_RANGE = 0;
    
    private final int MIN_LINE = 1;
    private final int MAX_LINE = 99;
    private final int LINE_NOT_IN_RANGE = 1;
    
    private final int SECOND_IN_MIN =60;

    /**
     * Constructs a BusArrival object.
     * with line number, number of passengers, and time(hour, minute and second) of arrival if lineNum is illegal it will be set to 1. if other parameters are illegal they will be set to 0.
     * 
     * @param lineNum The bus line number (should be between 1-99)
     * @param pass The number of passengers (should be between 0-70)
     * @param h The hour of bus arrival (should be between 0-23)
     * @param m The minute of bus arrival (should be between 0-59)
     * @param s The second of bus arrival (should be between 0-59)
     */
    public BusArrival(int lineNum, int pass, int h, int m, int s)
    {
        if(lineNum >= MIN_LINE && lineNum <= MAX_LINE)
            _lineNumber = lineNum;
        else
            _lineNumber = LINE_NOT_IN_RANGE;
        if(pass >= MIN_PASSENGERS && pass <= MAX_PASSENGERS)
            _noOfPassengers = pass;
        else
            _noOfPassengers = PASSENGER_NOT_IN_RANGE;
        _arrivalTime = new Time1 (h,m,s); // using constructor
    }

    /**
     * Constructs a BusArrival object.
     * with line number, number of passengers, and time of arrival if lineNum is illegal it will be set to 1. if pass is illegal it will be set to 0.
     * 
     * @param lineNum The bus line number (should be between 1-99)
     * @param pass The number of passengers (should be between 0-70)
     * @param t The time of bus arrival
     */
    BusArrival(int lineNum, int pass, Time1 t)
    {
        if(lineNum >= MIN_LINE && lineNum <= MAX_LINE)
            _lineNumber = lineNum;
        else
            _lineNumber = LINE_NOT_IN_RANGE;
        if(pass >= MIN_PASSENGERS && pass <= MAX_PASSENGERS)
            _noOfPassengers = pass;
        else
            _noOfPassengers = PASSENGER_NOT_IN_RANGE;
        _arrivalTime = new Time1 (t); //using copy constructor
    }

    /**
     * Copy constructor for a BusArrival.
     * Constructs a BusArrival with the same attributes as another BusArrival.
     * 
     * @param other The BusArrival object from which to construct the new BusArrival.
     */
    public BusArrival (BusArrival other)
    {
        _lineNumber = other._lineNumber;
        _noOfPassengers = other._noOfPassengers;
        _arrivalTime = new Time1 (other._arrivalTime); //using copy constructor
    }

    /**
     * Returns the bus line number.
     * 
     * @return the bus line number.
     */
    public int getLineNum()
    {
        return _lineNumber;
    }

    /**
     * Returns the number of passengers.
     * 
     * @return the number of passengers.
     */
    public int getNoOfPass()
    {
        return _noOfPassengers;
    }

    /**
     * Returns the bus arrival time.
     * 
     * @return the bus arrival time
     */
    public Time1 getArrivalTime()
    {
        return new Time1(_arrivalTime); //using copy constructor
    }

    /**
     * Changes the BusArrival's line number. if the parameter is illegal the line number will remain unchanged
     * 
     * @param num The BusArrival's new line number.
     */
    public void setLineNum(int num)
    {
        if(num >= MIN_LINE && num <= MAX_LINE)
            _lineNumber = num;
    }

    /**
     * Changes the BusArrival's number of passengers. if the parameter is illegal the number of passengers will remain unchanged
     * 
     * @param num The BusArrival's new number of passengers.
     */
    public void setNoOfPass (int num)
    {
        if(num >= MIN_PASSENGERS && num <= MAX_PASSENGERS)
            _noOfPassengers = num;
    }

    /**
     * Changes the BusArrival's time.
     * 
     * @param t The BusArrival's new time.
     */

    public void setArrivalTime(Time1 t)
    {
        _arrivalTime = new Time1 (t); //using copy constructor
    }

    /**
     * Checks if the received BusArrival is equal to this BusArrival.
     * 
     * @param other The BusArrival to be compared with this BusArrival
     * @return true if the received BusArrival is equal to this BusArrival
     */
    public boolean equals(BusArrival other)
    {
        // Using equals method in Time1 class to compare the times of the two buses
        if(_lineNumber == other._lineNumber && _noOfPassengers == other._noOfPassengers && _arrivalTime.equals(other._arrivalTime))
            return true;
        return false;
    }

    /**
     * Returns a string representation of this BusArrival (for example: "Bus no. 27 arrived at 09:24:10 with 13 passengers").
     * 
     * @return String representation of this BusArrival (for example: "Bus no. 27 arrived at 09:24:10 with 13 passengers").
     */
    public String toString()
    {
        return "Bus no. " + _lineNumber + " arrived at " + _arrivalTime + " with " + _noOfPassengers + " passengers";
    }

    /**
     * Checks if this bus's number of passengers is larger than other bus's number of passengers.
     * 
     * @param other The BusArrival to be compared with this BusArrival
     * @return true if this bus's number of passengers is larger than other bus's number of passengers. false otherwise
     */
    public boolean fuller (BusArrival other)
    {
        if (_noOfPassengers > other._noOfPassengers)
            return true;
        return false;
    }

    /**
     * Checks if this bus's arrival time is before other bus's arrival time.
     * 
     * @param other The BusArrival to be compared with this BusArrival
     * @return true if this bus's arrival time is before other bus's arrival time. false otherwise
     */
    public boolean before (BusArrival other)
    {
        if(_arrivalTime.before(other._arrivalTime)) // Using before method in Time1 to compare the times of the two buses
            return true;
        return false;
    }

    /**
     * Checks if this bus's number of passengers is equal to the maximum number of passengers allowed.
     * 
     * @return true if this bus's number of passengers is equal to the maximum number of passengers allowed. false otherwise
     */
    public boolean isFull()
    {
        if(_noOfPassengers == MAX_PASSENGERS)
            return true;
        return false;
    }

    /**
     * Calculates the difference (in minutes) between this bus arrival time and other.
     * 
     * @param other The time to check the difference with.
     * @return int difference in minutes
     */
    public int elapsedTime (BusArrival other)
    {
        return Math.abs(_arrivalTime.secFromMidnight() - other._arrivalTime.secFromMidnight()) / SECOND_IN_MIN; // Make sure the difference is positive
    }

}
