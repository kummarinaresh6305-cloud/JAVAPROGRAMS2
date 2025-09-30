package Collection;
import java.util.*;
import java.util.function.Predicate;

public class PalindromeFilter {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("madam", "apple", "racecar", "hello",
        		"noon", "world", "level", "java", "refer", "civic");

        Predicate<String> isPalindrome = word -> word
        		.equalsIgnoreCase(new StringBuilder(word)
        				.reverse().toString());

        List<String> palindromes = new ArrayList<>();
        for (String word : words) {
            if (isPalindrome.test(word)) {
                palindromes.add(word);
            }
        }
        System.out.println("Palindromes: " + palindromes);
    }
}
