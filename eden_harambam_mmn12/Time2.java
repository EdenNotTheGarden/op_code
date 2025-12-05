/**
 *Represents time - hours:minutes:seconds. Values must represent a proper time.
 *
 * @author Eden Harambam
 * @version 30/04/2025
 */
public class Time2
{
    // Declaration of variables
    private int _secFromMid;

    //finals
    private final int MIN_HOUR = 0;
    private final int MAX_HOUR = 23;

    private final int MIN_MINUTE = 0;
    private final int MAX_MINUTE = 59;

    private final int MIN_SECOND = 0;
    private final int MAX_SECOND = 59;

    private final int NOT_IN_RANGE = 0;

    private final int MIN_IN_HOUR = 60;
    private final int SECOND_IN_MIN = 60;

    /**
     * Calculating the hour in time _secFromMid
     * Using the math conversion of hours to seconds
     * 
     * @return number of hours in _secFromMid
     */
    private int hoursInSecFromMid()
    {
        return _secFromMid / MIN_IN_HOUR / SECOND_IN_MIN; // for example, 27020 second will return 7 hours
    }

    /**
     * Converts the number of hours to seconds
     * Using the math conversion of seconds to hours
     * 
     * @return number of seconds that represnt hours
     */
    private int hoursToSeconds(int hours) // for _secFromMid (this.hoursInSecFromMid())
    {
        return hours * MIN_IN_HOUR * SECOND_IN_MIN; // for example, 27020 second will return 25200 seconds
    }

    /**
     * Calculating the minutes in time _secFromMid
     * Using the math conversion of minutes to seconds
     * 
     * @return number of minutes in _secFromMid
     */
    private int minInSecFromMid()
    {
        return (_secFromMid - this.hoursToSeconds(this.hoursInSecFromMid()))/SECOND_IN_MIN; // for example, 27020 second will return 30 minutes
    }

    /**
     * Converts the number of minutes to seconds
     * Using the math conversion of seconds to minutes
     * 
     * @return number of seconds that represnt minutes
     */
    private int minutesToSeconds(int minutes) // for _secFromMid (this.minInSecFromMid())
    {
        return minutes * SECOND_IN_MIN; // for example, 27020 second will return 1800 seconds
    }

    /**
     * Calculating the seconds in time _secFromMid
     * Subtracting the hours and minutes from _secFromMid 
     * 
     * @return number of seconds in _secFromMid
     */
    private int secInSecFromMid()
    {
        return (_secFromMid - this.hoursToSeconds(this.hoursInSecFromMid()) - this.minutesToSeconds(this.minInSecFromMid())); // for example, 27020 second will return 20 seconds
    }

    /**
     * Constructs a Time2 object .
     * Constructs a new time instance with the specified hour, minute and second. 
     * hour should be between 0-23, otherwise it should be set to 0. minute and second
     * should be between 0-59, otherwise they should be set to 0.
     * 
     * @param h hour
     * @param m minute
     * @param s second
     */
    public Time2(int h, int m, int s)
    {
        // initialise instance variables
        int hoursInSeconds = 0;
        int minInSeconds = 0;
        int second = 0;
        if (h >= MIN_HOUR && h <= MAX_HOUR)
            hoursInSeconds = this.hoursToSeconds(h);
        else 
            hoursInSeconds = NOT_IN_RANGE;

        if (m >= MIN_MINUTE && m <= MAX_MINUTE)
            minInSeconds = this.minutesToSeconds (m);
        else
            minInSeconds = NOT_IN_RANGE;

        if ( s>= MIN_SECOND && s <= MAX_SECOND)
            second = s; // _secFromMid represents seconds
        else
            second = NOT_IN_RANGE;
        _secFromMid = hoursInSeconds + minInSeconds + second;
    }

    /**
     * Copy constructor for Time2.
     * Constructs a time with the same variables as another time.
     * 
     * @param other The time object from which to construct the new time
     */
    public Time2(Time2 other)
    {
        _secFromMid = other._secFromMid;
    }

    /**
     * Returns the hour of the time.
     * 
     * @return int the hour of the time
     */
    public int getHour()
    {
        return this.hoursInSecFromMid();
    }

    /**
     * Returns the minute of the time.
     * 
     * @return int the minute of the time
     */
    public int getMinute()
    {
        return this.minInSecFromMid();
    }

    /**
     * Returns the second of the time.
     * 
     * @return int the second of the time
     */
    public int getSecond()
    {
        return this.secInSecFromMid();
    }

    /**
     * Changes the hour of the time. If illegal number is received hour will remain unchanged.
     * 
     * @param num The new hour
     */
    public void setHour(int num)
    {
        if ((num >= MIN_HOUR) && (num <= MAX_HOUR))
            _secFromMid =_secFromMid - this.hoursToSeconds(this.hoursInSecFromMid()) + hoursToSeconds(num);
    }

    /**
     * Changes the minute of the time. If illegal number is received minute will remain unchanged.
     * 
     * @param num The new minute
     */
    public void setMinute(int num)
    {
        if ((num >= MIN_MINUTE) && ( num <= MAX_MINUTE))
            _secFromMid =_secFromMid - this.minutesToSeconds(this.minInSecFromMid()) + minutesToSeconds(num);
    }

    /**
     * Changes the second of the time. If illegal number is received second will remain unchanged.
     * 
     * @param num The new second
     */
    public void setSecond(int num)
    {
        if (( num >= MIN_SECOND) && (num <= MAX_SECOND))
            _secFromMid = _secFromMid - this.secInSecFromMid() + num;
    }

    /**
     *Calculate seconds since midnight.
     *
     * @return int seconds passed since midnight
     */
    public int secFromMidnight()
    {
        return _secFromMid; // _secFromMid represents the time in seconds since midnight 
    }

    /**
     *Checks if the received time is equal to this time.
     *
     * @param other The time to be compared with this time
     * @return boolean true if the received time is equal to this time, otherwise return false
     */
    public boolean equals (Time2 other)
    {
        if(_secFromMid == other._secFromMid) // Compare _secFromMid between the two objects that it represents the sum of the hours, minutes and second
            return true;
        return false;
    }

    /**
     *Checks if this time is before a received time.
     *
     * @param other The time to check if this time is before
     * @return boolean true if this time is before other time, otherwise return false
     */

    public boolean before (Time2 other)
    {
        if (_secFromMid < other._secFromMid)
            return true;
        return false;
    }

    /**
     *Checks if this time is after a received time.
     *
     * @param other The time to check if this time is after
     * @return boolean true if this time is after other time, otherwise return false
     */
    public boolean after (Time2 other)
    {
        return other.before(this); 
    }

    /**
     *Calculates the difference (in seconds) between two times.
     *
     * @param other The time to check the difference with. Assumption: this time is after other time
     * @return int difference in seconds
     */
    public int difference (Time2 other)
    {
        return (_secFromMid - other._secFromMid); // asumming this time is later than other time
    }

    /**
     *Returns a string representation of this time (hh:mm:ss).
     *
     * @return String representation of this time (hh:mm:ss).
     */
    public String toString()
    {
        // We need to add 0 before the number if it's a single-digit number to match the number to the time pattern
        // Use in private methods: hoursInSecFromMid() , minInSecFromMid() and secInSecFromMid()
        String time = "";
        if(this.hoursInSecFromMid() < 10)
            time += "0";
        time += this.hoursInSecFromMid() + ":";
        if(this.minInSecFromMid() < 10)
            time += "0";
        time += this.minInSecFromMid() + ":";
        if(this.secInSecFromMid() <10)
            time += "0";
        time += this.secInSecFromMid();
        return time;
    }

}
