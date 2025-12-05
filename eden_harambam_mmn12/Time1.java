/**
 * Represents time - hours:minutes:seconds. Values must represent a proper time.
 *
 * @author Eden Harambam
 * @version 30/04/2025
 */
public class Time1
{
    // Declaration of variables
    private int _hour;
    private int _minute;
    private int _second;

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
     * Constructs a Time1 object .
     * Constructs a new time instance with the specified hour, minute and second. 
     * hour should be between 0-23, otherwise it should be set to 0. minute and second
     * should be between 0-59, otherwise they should be set to 0.
     * 
     * @param h hour
     * @param m minute
     * @param s second
     */
    public Time1(int h, int m, int s)
    {
        if (h >= MIN_HOUR && h <= MAX_HOUR)
            _hour = h;
        else 
            _hour = NOT_IN_RANGE;

        if (m >= MIN_MINUTE && m <= MAX_MINUTE)
            _minute = m;
        else
            _minute = NOT_IN_RANGE;

        if ( s>= MIN_SECOND && s <= MAX_SECOND)
            _second = s;
        else
            _second = NOT_IN_RANGE;
    }

    /**
     * Copy constructor for Time1.
     * Constructs a time with the same variables as another time.
     * 
     * @param other The time object from which to construct the new time
     */
    public Time1(Time1 other)
    {
        _hour = other._hour;
        _minute = other._minute;
        _second = other._second;
    }

    /**
     * Returns the hour of the time.
     * 
     * @return The hour of the time
     */
    public int getHour()
    {
        return _hour;
    }

    /**
     * Returns the minute of the time.
     * 
     * @return The minute of the time
     */
    public int getMinute()
    {
        return _minute;
    }

    /**
     * Returns the second of the time.
     * 
     * @return The second of the time
     */
    public int getSecond()
    {
        return _second;
    }

    /**
     * Changes the hour of the time. If illegal number is received hour will remain unchanged.
     * 
     * @param num The new hour
     */
    public void setHour(int num)
    {
        if ((num >= MIN_HOUR) && (num <= MAX_HOUR))
            _hour = num;
    }

    /**
     * Changes the minute of the time. If illegal number is received minute will remain unchanged.
     * 
     * @param num The new minute
     */
    public void setMinute(int num)
    {
        if ((num >= MIN_MINUTE) && ( num <= MAX_MINUTE))
            _minute = num;
    }

    /**
     * Changes the second of the time. If illegal number is received second will remain unchanged.
     * 
     * @param num The new second
     */
    public void setSecond(int num)
    {
        if (( num >= MIN_SECOND) && (num <= MAX_SECOND))
            _second = num;
    }

    /**
     *Calculate seconds since midnight.
     *
     * @return Seconds passed since midnight
     */
    public int secFromMidnight()
    {
        // Convert the entire hour to minutes - hour and min convert to second and summing up the conversion with seconds.
        return (_second + (_minute * SECOND_IN_MIN) + (_hour * MIN_IN_HOUR * SECOND_IN_MIN));
    }

    /**
     *Checks if the received time is equal to this time.
     *
     * @param other The time to be compared with this time
     * @return true if the received time is equal to this time
     */
    public boolean equals (Time1 other)
    {
        // Compare the hours, minutes and seconds
        if((_hour == other._hour) && (_minute == other._minute) && (_second == other._second))
            return true;
        return false;
    }

    /**
     *Checks if this time is before a received time.
     *
     * @param other The time to check if this time is before
     * @return true if this time is before other time
     */
    public boolean before (Time1 other)
    {
        if(_hour < other._hour)
            return true;
        if(_hour == other._hour)
        {
            if(_minute < other._minute)
                return true;
            if (_minute == other._minute)
            {
                if ( _second < other._second )
                    return true;
                return false; // this >= other , seconds
            }
            return false; // this > other , minutes
        }
        return false; // this > other , hours 
    }

    /**
     *Checks if this time is after a received time.
     *
     * @param other The time to check if this time is after
     * @return true if this time is after other time
     */
    public boolean after (Time1 other)
    {
        return other.before(this); 
    }

    /**
     *Calculates the difference (in seconds) between two times.
     *
     * @param other The time to check the difference with. Assumption: this time is after other time
     * @return int difference in seconds
     */
    public int difference (Time1 other)
    {
        int secondInThis = this.secFromMidnight();
        int secondInOther = other.secFromMidnight();
        return (secondInThis - secondInOther); // asumming this time is later than other time
    }

    /**
     *Returns a string representation of this time (hh:mm:ss).
     *
     * @return String representation of this time (hh:mm:ss).
     */
    public String toString()
    {
        // We need to add 0 before the number if it's a single-digit number to match the number to the time pattern
        String time = "";
        if(_hour < 10)
            time += "0";
        time += _hour + ":";
        if(_minute < 10)
            time += "0";
        time += _minute + ":";
        if(_second <10)
            time += "0";
        time += _second;
        return time;
    }

}
