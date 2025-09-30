package Collection;
interface DigitCounter {
    int count(int n);
}
class NumberUtils {
    public static int digitCount(int n) {
        return String.valueOf(Math.abs(n)).length();
    }
}
public class StaticMethodReferenceDemo {
    public static void main(String[] args) {
        DigitCounter counter = NumberUtils::digitCount;
        int number = 12345;
        System.out.println("Digit count of " + number + " is: " + counter.count(number));
    }
}
