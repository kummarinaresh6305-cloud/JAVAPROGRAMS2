package collections;
import java.util.*;
public class ReverseStrings {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<>(Arrays.asList(
            "apple", "banana", "cherry", "date", "elderberry",
            "fig", "grape", "honeydew", "kiwi", "lemon"
        ));
        System.out.println("Original List:");
        System.out.println(al);

        System.out.println("\nReversed Strings:");
        al.forEach(str -> System.out.println(new StringBuilder(str).reverse().toString()));
    }
}