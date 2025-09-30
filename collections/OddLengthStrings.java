package collections;
import java.util.*;
public class OddLengthStrings {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<>(Arrays.asList(
            "apple", "banana", "cherry", "date", "fig",
            "grape", "kiwi", "lemon", "mango", "nectarine"
        ));
        System.out.println("Strings with Odd Length:");
        al.stream()
          .filter(str -> str.length() % 2 != 0)
          .forEach(System.out::println);
    }
}