package Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
public class NegativeEvenFilter {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(5, -2, -3, -4, 6, -8, 9, -10);
        
        List<Integer> negativeEven = numbers.stream()
            .filter(n -> n < 0 && n % 2 == 0)
            .collect(Collectors.toList());
        
        System.out.println("Negative even numbers: " + negativeEven);
    }
}