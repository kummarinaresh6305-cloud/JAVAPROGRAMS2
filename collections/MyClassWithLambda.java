package collections;
interface WordCount {
    int count(String str);
}
public class MyClassWithLambda {
    public static void main(String[] args) {
        WordCount wc = (str) -> {
            if (str == null || str.trim().isEmpty()) return 0;
            return str.trim().split("\\s+").length;
        };
        String input = "Java lambda expressions are powerful";
        System.out.println("Input: " + input);
        System.out.println("Word Count: " + wc.count(input));
    }
}