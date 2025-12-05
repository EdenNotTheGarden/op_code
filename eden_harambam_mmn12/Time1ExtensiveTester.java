
/**
 * Write a description of class Time1ExtensiveTester here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Time1ExtensiveTester
{
    public static void main(String[] args) {
        System.out.println("********** Extensive Testing for Time1 Class **********");

        // =====================================================================
        // 1. Testing Constructors with Various Edge Cases
        // =====================================================================
        System.out.println("\n\n1. TESTING CONSTRUCTORS WITH EDGE CASES:");
        
        // 1.1 Testing valid values
        System.out.println("\n\t1.1 Testing valid values (10, 30, 45):");
        Time1 t1 = new Time1(10, 30, 45);
        System.out.println("\tTime1 t1 is: " + t1 + " (should be 10:30:45)");
        
        // 1.2 Testing lower boundary values
        System.out.println("\n\t1.2 Testing lower boundary values (0, 0, 0):");
        Time1 t2 = new Time1(0, 0, 0);
        System.out.println("\tTime1 t2 is: " + t2 + " (should be 00:00:00)");
        
        // 1.3 Testing upper boundary values
        System.out.println("\n\t1.3 Testing upper boundary values (23, 59, 59):");
        Time1 t3 = new Time1(23, 59, 59);
        System.out.println("\tTime1 t3 is: " + t3 + " (should be 23:59:59)");
        
        // 1.4 Testing hour out of range (below)
        System.out.println("\n\t1.4 Testing hour out of range (below) (-5, 30, 45):");
        Time1 t4 = new Time1(-5, 30, 45);
        System.out.println("\tTime1 t4 is: " + t4 + " (hour should be set to 0: 00:30:45)");
        
        // 1.5 Testing hour out of range (above)
        System.out.println("\n\t1.5 Testing hour out of range (above) (24, 30, 45):");
        Time1 t5 = new Time1(24, 30, 45);
        System.out.println("\tTime1 t5 is: " + t5 + " (hour should be set to 0: 00:30:45)");
        
        // 1.6 Testing minute out of range (below)
        System.out.println("\n\t1.6 Testing minute out of range (below) (10, -5, 45):");
        Time1 t6 = new Time1(10, -5, 45);
        System.out.println("\tTime1 t6 is: " + t6 + " (minute should be set to 0: 10:00:45)");
        
        // 1.7 Testing minute out of range (above)
        System.out.println("\n\t1.7 Testing minute out of range (above) (10, 60, 45):");
        Time1 t7 = new Time1(10, 60, 45);
        System.out.println("\tTime1 t7 is: " + t7 + " (minute should be set to 0: 10:00:45)");
        
        // 1.8 Testing second out of range (below)
        System.out.println("\n\t1.8 Testing second out of range (below) (10, 30, -5):");
        Time1 t8 = new Time1(10, 30, -5);
        System.out.println("\tTime1 t8 is: " + t8 + " (second should be set to 0: 10:30:00)");
        
        // 1.9 Testing second out of range (above)
        System.out.println("\n\t1.9 Testing second out of range (above) (10, 30, 60):");
        Time1 t9 = new Time1(10, 30, 60);
        System.out.println("\tTime1 t9 is: " + t9 + " (second should be set to 0: 10:30:00)");
        
        // 1.10 Testing multiple values out of range
        System.out.println("\n\t1.10 Testing multiple out of range values (25, -1, 60):");
        Time1 t10 = new Time1(25, -1, 60);
        System.out.println("\tTime1 t10 is: " + t10 + " (should be 00:00:00)");

        // =====================================================================
        // 2. Testing Copy Constructor
        // =====================================================================
        System.out.println("\n\n2. TESTING COPY CONSTRUCTOR:");
        
        // 2.1 Testing basic copy functionality
        System.out.println("\n\t2.1 Testing basic copy functionality:");
        Time1 original = new Time1(12, 34, 56);
        Time1 copy = new Time1(original);
        System.out.println("\tOriginal: " + original + ", Copy: " + copy + " (should be identical)");
        System.out.println("\tAre they equal? " + original.equals(copy) + " (should be true)");
        
        // 2.2 Testing deep copy (modifying original should not affect copy)
        System.out.println("\n\t2.2 Testing deep copy (changing original):");
        original.setHour(8);
        original.setMinute(15);
        original.setSecond(30);
        System.out.println("\tOriginal after change: " + original + ", Copy: " + copy + " (copy should remain 12:34:56)");
        System.out.println("\tAre they still equal? " + original.equals(copy) + " (should be false)");

        // =====================================================================
        // 3. Testing getters
        // =====================================================================
        System.out.println("\n\n3. TESTING GETTERS:");
        Time1 t11 = new Time1(15, 45, 30);
        System.out.println("\n\tTime1 object: " + t11);
        System.out.println("\tgetHour(): " + t11.getHour() + " (should be 15)");
        System.out.println("\tgetMinute(): " + t11.getMinute() + " (should be 45)");
        System.out.println("\tgetSecond(): " + t11.getSecond() + " (should be 30)");

        // =====================================================================
        // 4. Testing setters
        // =====================================================================
        System.out.println("\n\n4. TESTING SETTERS:");
        Time1 t12 = new Time1(10, 20, 30);
        System.out.println("\n\t4.1 Initial time: " + t12);
        
        // 4.2 Testing valid hour values
        System.out.println("\n\t4.2 Testing valid hour values:");
        t12.setHour(5);
        System.out.println("\tAfter setHour(5): " + t12 + " (should be 05:20:30)");
        t12.setHour(0);
        System.out.println("\tAfter setHour(0): " + t12 + " (should be 00:20:30)");
        t12.setHour(23);
        System.out.println("\tAfter setHour(23): " + t12 + " (should be 23:20:30)");
        
        // 4.3 Testing invalid hour values
        System.out.println("\n\t4.3 Testing invalid hour values:");
        t12.setHour(-1);
        System.out.println("\tAfter setHour(-1): " + t12 + " (should remain 23:20:30)");
        t12.setHour(24);
        System.out.println("\tAfter setHour(24): " + t12 + " (should remain 23:20:30)");
        
        // 4.4 Testing valid minute values
        System.out.println("\n\t4.4 Testing valid minute values:");
        t12.setMinute(5);
        System.out.println("\tAfter setMinute(5): " + t12 + " (should be 23:05:30)");
        t12.setMinute(0);
        System.out.println("\tAfter setMinute(0): " + t12 + " (should be 23:00:30)");
        t12.setMinute(59);
        System.out.println("\tAfter setMinute(59): " + t12 + " (should be 23:59:30)");
        
        // 4.5 Testing invalid minute values
        System.out.println("\n\t4.5 Testing invalid minute values:");
        t12.setMinute(-1);
        System.out.println("\tAfter setMinute(-1): " + t12 + " (should remain 23:59:30)");
        t12.setMinute(60);
        System.out.println("\tAfter setMinute(60): " + t12 + " (should remain 23:59:30)");
        
        // 4.6 Testing valid second values
        System.out.println("\n\t4.6 Testing valid second values:");
        t12.setSecond(5);
        System.out.println("\tAfter setSecond(5): " + t12 + " (should be 23:59:05)");
        t12.setSecond(0);
        System.out.println("\tAfter setSecond(0): " + t12 + " (should be 23:59:00)");
        t12.setSecond(59);
        System.out.println("\tAfter setSecond(59): " + t12 + " (should be 23:59:59)");
        
        // 4.7 Testing invalid second values
        System.out.println("\n\t4.7 Testing invalid second values:");
        t12.setSecond(-1);
        System.out.println("\tAfter setSecond(-1): " + t12 + " (should remain 23:59:59)");
        t12.setSecond(60);
        System.out.println("\tAfter setSecond(60): " + t12 + " (should remain 23:59:59)");

        // =====================================================================
        // 5. Testing toString method
        // =====================================================================
        System.out.println("\n\n5. TESTING toString METHOD:");
        
        // 5.1 Testing lower boundary
        Time1 t13 = new Time1(0, 0, 0);
        System.out.println("\n\t5.1 Testing lower boundary (00:00:00):");
        System.out.println("\ttoString result: \"" + t13.toString() + "\" (should be exactly 8 characters)");
        System.out.println("\tString length: " + t13.toString().length() + " (should be 8)");
        
        // 5.2 Testing upper boundary
        Time1 t14 = new Time1(23, 59, 59);
        System.out.println("\n\t5.2 Testing upper boundary (23:59:59):");
        System.out.println("\ttoString result: \"" + t14.toString() + "\" (should be exactly 8 characters)");
        System.out.println("\tString length: " + t14.toString().length() + " (should be 8)");
        
        // 5.3 Testing single digits with leading zeros
        Time1 t15 = new Time1(1, 2, 3);
        System.out.println("\n\t5.3 Testing single digits with leading zeros (01:02:03):");
        System.out.println("\ttoString result: \"" + t15.toString() + "\" (should have leading zeros)");
        System.out.println("\tString length: " + t15.toString().length() + " (should be 8)");

        // =====================================================================
        // 6. Testing secFromMidnight
        // =====================================================================
        System.out.println("\n\n6. TESTING secFromMidnight:");
        
        // 6.1 Testing lower boundary
        Time1 t16 = new Time1(0, 0, 0);
        System.out.println("\n\t6.1 Testing lower boundary (00:00:00):");
        int sec1 = t16.secFromMidnight();
        System.out.println("\tsecFromMidnight: " + sec1 + " (should be 0)");
        
        // 6.2 Testing upper boundary
        Time1 t17 = new Time1(23, 59, 59);
        System.out.println("\n\t6.2 Testing upper boundary (23:59:59):");
        int sec2 = t17.secFromMidnight();
        System.out.println("\tsecFromMidnight: " + sec2 + " (should be 86399)");
        
        // 6.3 Testing random time
        Time1 t18 = new Time1(12, 34, 56);
        System.out.println("\n\t6.3 Testing random time (12:34:56):");
        int sec3 = t18.secFromMidnight();
        int expected = 12*3600 + 34*60 + 56;
        System.out.println("\tsecFromMidnight: " + sec3 + " (should be " + expected + ")");
        
        // 6.4 Testing with only hours
        Time1 t19 = new Time1(5, 0, 0);
        System.out.println("\n\t6.4 Testing with only hours (05:00:00):");
        int sec4 = t19.secFromMidnight();
        System.out.println("\tsecFromMidnight: " + sec4 + " (should be 18000)");
        
        // 6.5 Testing with only minutes
        Time1 t20 = new Time1(0, 30, 0);
        System.out.println("\n\t6.5 Testing with only minutes (00:30:00):");
        int sec5 = t20.secFromMidnight();
        System.out.println("\tsecFromMidnight: " + sec5 + " (should be 1800)");
        
        // 6.6 Testing with only seconds
        Time1 t21 = new Time1(0, 0, 45);
        System.out.println("\n\t6.6 Testing with only seconds (00:00:45):");
        int sec6 = t21.secFromMidnight();
        System.out.println("\tsecFromMidnight: " + sec6 + " (should be 45)");

        // =====================================================================
        // 7. Testing equals method
        // =====================================================================
        System.out.println("\n\n7. TESTING equals METHOD:");
        
        // 7.1 Testing identical times
        Time1 t22 = new Time1(14, 30, 45);
        Time1 t23 = new Time1(14, 30, 45);
        System.out.println("\n\t7.1 Testing identical times (14:30:45 and 14:30:45):");
        boolean equal1 = t22.equals(t23);
        System.out.println("\tEquals result: " + equal1 + " (should be true)");
        
        // 7.2 Testing different times
        Time1 t24 = new Time1(14, 30, 45);
        Time1 t25 = new Time1(15, 30, 45);
        System.out.println("\n\t7.2 Testing different times - different hour (14:30:45 and 15:30:45):");
        boolean equal2 = t24.equals(t25);
        System.out.println("\tEquals result: " + equal2 + " (should be false)");
        
        // 7.3 Testing with different minutes
        Time1 t26 = new Time1(14, 30, 45);
        Time1 t27 = new Time1(14, 31, 45);
        System.out.println("\n\t7.3 Testing different times - different minute (14:30:45 and 14:31:45):");
        boolean equal3 = t26.equals(t27);
        System.out.println("\tEquals result: " + equal3 + " (should be false)");
        
        // 7.4 Testing with different seconds
        Time1 t28 = new Time1(14, 30, 45);
        Time1 t29 = new Time1(14, 30, 46);
        System.out.println("\n\t7.4 Testing different times - different second (14:30:45 and 14:30:46):");
        boolean equal4 = t28.equals(t29);
        System.out.println("\tEquals result: " + equal4 + " (should be false)");
        
        // 7.5 Testing object with itself
        Time1 t30 = new Time1(14, 30, 45);
        System.out.println("\n\t7.5 Testing object with itself (14:30:45):");
        boolean equal5 = t30.equals(t30);
        System.out.println("\tEquals result: " + equal5 + " (should be true)");

        // =====================================================================
        // 8. Testing before method
        // =====================================================================
        System.out.println("\n\n8. TESTING before METHOD:");
        
        // 8.1 Testing earlier time vs later time
        Time1 t31 = new Time1(10, 30, 45);
        Time1 t32 = new Time1(11, 30, 45);
        System.out.println("\n\t8.1 Testing earlier time vs later time (10:30:45 before 11:30:45):");
        boolean before1 = t31.before(t32);
        System.out.println("\tBefore result: " + before1 + " (should be true)");
        
        // 8.2 Testing later time vs earlier time
        System.out.println("\n\t8.2 Testing later time vs earlier time (11:30:45 before 10:30:45):");
        boolean before2 = t32.before(t31);
        System.out.println("\tBefore result: " + before2 + " (should be false)");
        
        // 8.3 Testing identical times
        Time1 t33 = new Time1(10, 30, 45);
        Time1 t34 = new Time1(10, 30, 45);
        System.out.println("\n\t8.3 Testing identical times (10:30:45 before 10:30:45):");
        boolean before3 = t33.before(t34);
        System.out.println("\tBefore result: " + before3 + " (should be false)");
        
        // 8.4 Testing same hour, different minute
        Time1 t35 = new Time1(10, 30, 45);
        Time1 t36 = new Time1(10, 31, 45);
        System.out.println("\n\t8.4 Testing same hour, different minute (10:30:45 before 10:31:45):");
        boolean before4 = t35.before(t36);
        System.out.println("\tBefore result: " + before4 + " (should be true)");
        
        // 8.5 Testing same hour and minute, different second
        Time1 t37 = new Time1(10, 30, 45);
        Time1 t38 = new Time1(10, 30, 46);
        System.out.println("\n\t8.5 Testing same hour and minute, different second (10:30:45 before 10:30:46):");
        boolean before5 = t37.before(t38);
        System.out.println("\tBefore result: " + before5 + " (should be true)");
        
        // 8.6 Testing lower and upper boundary
        Time1 t39 = new Time1(0, 0, 0);
        Time1 t40 = new Time1(23, 59, 59);
        System.out.println("\n\t8.6 Testing lower and upper boundary (00:00:00 before 23:59:59):");
        boolean before6 = t39.before(t40);
        System.out.println("\tBefore result: " + before6 + " (should be true)");

        // =====================================================================
        // 9. Testing after method
        // =====================================================================
        System.out.println("\n\n9. TESTING after METHOD:");
        
        // 9.1 Testing later time vs earlier time
        Time1 t41 = new Time1(11, 30, 45);
        Time1 t42 = new Time1(10, 30, 45);
        System.out.println("\n\t9.1 Testing later time vs earlier time (11:30:45 after 10:30:45):");
        boolean after1 = t41.after(t42);
        System.out.println("\tAfter result: " + after1 + " (should be true)");
        
        // 9.2 Testing earlier time vs later time
        System.out.println("\n\t9.2 Testing earlier time vs later time (10:30:45 after 11:30:45):");
        boolean after2 = t42.after(t41);
        System.out.println("\tAfter result: " + after2 + " (should be false)");
        
        // 9.3 Testing identical times
        Time1 t43 = new Time1(10, 30, 45);
        Time1 t44 = new Time1(10, 30, 45);
        System.out.println("\n\t9.3 Testing identical times (10:30:45 after 10:30:45):");
        boolean after3 = t43.after(t44);
        System.out.println("\tAfter result: " + after3 + " (should be false)");
        
        // 9.4 Testing same hour, different minute
        Time1 t45 = new Time1(10, 31, 45);
        Time1 t46 = new Time1(10, 30, 45);
        System.out.println("\n\t9.4 Testing same hour, different minute (10:31:45 after 10:30:45):");
        boolean after4 = t45.after(t46);
        System.out.println("\tAfter result: " + after4 + " (should be true)");
        
        // 9.5 Testing same hour and minute, different second
        Time1 t47 = new Time1(10, 30, 46);
        Time1 t48 = new Time1(10, 30, 45);
        System.out.println("\n\t9.5 Testing same hour and minute, different second (10:30:46 after 10:30:45):");
        boolean after5 = t47.after(t48);
        System.out.println("\tAfter result: " + after5 + " (should be true)");
        
        // 9.6 Testing upper and lower boundary
        Time1 t49 = new Time1(23, 59, 59);
        Time1 t50 = new Time1(0, 0, 0);
        System.out.println("\n\t9.6 Testing upper and lower boundary (23:59:59 after 00:00:00):");
        boolean after6 = t49.after(t50);
        System.out.println("\tAfter result: " + after6 + " (should be true)");

        // =====================================================================
        // 10. Testing difference method
        // =====================================================================
        System.out.println("\n\n10. TESTING difference METHOD:");
        
        // 10.1 Testing basic difference
        Time1 t51 = new Time1(11, 30, 45);
        Time1 t52 = new Time1(10, 15, 30);
        System.out.println("\n\t10.1 Testing basic difference (11:30:45 - 10:15:30):");
        int diff1 = t51.difference(t52);
        int expectedDiff1 = (11 - 10) * 3600 + (30 - 15) * 60 + (45 - 30);
        System.out.println("\tDifference: " + diff1 + " seconds (should be " + expectedDiff1 + ")");
        
        // 10.2 Testing difference with only seconds
        Time1 t53 = new Time1(10, 15, 45);
        Time1 t54 = new Time1(10, 15, 30);
        System.out.println("\n\t10.2 Testing difference with only seconds (10:15:45 - 10:15:30):");
        int diff2 = t53.difference(t54);
        System.out.println("\tDifference: " + diff2 + " seconds (should be 15)");
        
        // 10.3 Testing difference with only minutes and seconds
        Time1 t55 = new Time1(10, 20, 45);
        Time1 t56 = new Time1(10, 15, 30);
        System.out.println("\n\t10.3 Testing difference with minutes and seconds (10:20:45 - 10:15:30):");
        int diff3 = t55.difference(t56);
        int expectedDiff3 = (20 - 15) * 60 + (45 - 30);
        System.out.println("\tDifference: " + diff3 + " seconds (should be " + expectedDiff3 + ")");
        
        // 10.4 Testing large difference
        Time1 t57 = new Time1(23, 59, 59);
        Time1 t58 = new Time1(0, 0, 0);
        System.out.println("\n\t10.4 Testing large difference (23:59:59 - 00:00:00):");
        int diff4 = t57.difference(t58);
        System.out.println("\tDifference: " + diff4 + " seconds (should be 86399)");
        
        // 10.5 Testing difference of identical times
        Time1 t59 = new Time1(12, 30, 45);
        Time1 t60 = new Time1(12, 30, 45);
        System.out.println("\n\t10.5 Testing difference of identical times (12:30:45 - 12:30:45):");
        int diff5 = t59.difference(t60);
        System.out.println("\tDifference: " + diff5 + " seconds (should be 0)");
        
        System.out.println("\n********** Extensive Testing for Time1 Class - Completed **********");
    }
}

