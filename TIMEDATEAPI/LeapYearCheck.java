package TIMEDATEAPI;
import java.time.Year;
public class LeapYearCheck {
    public static void main(String[] args) {
        int currentYear = Year.now().getValue();
        boolean isLeap = Year.isLeap(currentYear);

        System.out.println("Current Year: " + currentYear);
        System.out.println("Is Leap Year? " + isLeap);
    }
}
