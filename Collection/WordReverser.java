package Collection;
import java.util.*;
import java.util.function.Consumer;

public class WordReverser {
    public static void main(String[] args) {
        List<String> words = new ArrayList<>(Arrays.asList("hello", "world", "java", "code", "fun", "madam", "racecar", "level", "data", "stream"));

        Consumer<List<String>> reverseWords = list -> {
            for (int i = 0; i < list.size(); i++) {
                String reversed = new StringBuilder(list.get(i)).reverse().toString();
                list.set(i, reversed);
            }
        };

        reverseWords.accept(words);
        System.out.println("Reversed Words: " + words);
    }
}
