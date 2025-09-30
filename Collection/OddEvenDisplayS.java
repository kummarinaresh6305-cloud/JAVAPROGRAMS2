package Collection;
import java.util.*;
import java.util.function.Consumer;

public class OddEvenDisplayS {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(2, 5, 7, 8, 10, 13, 16, 19, 20, 25);

        Consumer<Integer> displayOddEven = num -> {
            String type = (num % 2 == 0) ? "even" : "odd";
            System.out.println(num + " " + type);
        };

        numbers.forEach(displayOddEven);
    }
}
