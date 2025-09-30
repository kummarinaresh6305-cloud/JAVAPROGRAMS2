package Collection;
import java.util.*;
import java.util.function.Function;
public class SumCalculator {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 10, 15, 20, 25, 30, 35, 40, 45, 50);

        Function<List<Integer>, Integer> sumFunction = list -> {
            int sum = 0;
            for (int num : list) sum += num;
            return sum;
        };
        System.out.println("Sum: " + sumFunction.apply(numbers));
    }
}
