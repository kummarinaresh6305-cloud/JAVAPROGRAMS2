package TIMEDATEAPI;
import java.time.DayOfWeek;
import java.time.LocalDate;

public class SecondSundayNextMonth {
    public static void main(String[] args) {
        LocalDate nextMonth = LocalDate.now().plusMonths(1).withDayOfMonth(1);
        int sundayCount = 0;

        while (true) {
            if (nextMonth.getDayOfWeek() == DayOfWeek.SUNDAY) {
                sundayCount++;
                if (sundayCount == 2) break;
            }
            nextMonth = nextMonth.plusDays(1);
        }

        System.out.println("Second Sunday of Next Month: " + nextMonth);
    }
}
