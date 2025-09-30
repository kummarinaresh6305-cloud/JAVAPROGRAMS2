package Collection;
import java.util.*;
import java.util.function.Predicate;

public class PerfectSquares {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(0, 1, 2, 3, 4, 5, 9, 10, 16, 20);

        Predicate<Integer> isPerfectSquare = num -> {
            int sqrt = (int) Math.sqrt(num);
            return sqrt * sqrt == num;
        };

        List<Integer> squares = new ArrayList<>();
        for (int num : numbers) {
            if (isPerfectSquare.test(num)) {
                squares.add(num);
            }
        }

        System.out.println("Perfect Squares: " + squares);
    }
}
