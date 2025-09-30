package COLLECTIONPROJECT;
import java.util.*;

public class StringOperations {
    public static ArrayList<String> performOperations(String s1, String s2) {
        ArrayList<String> results = new ArrayList<>();
        StringBuilder op1 = new StringBuilder();
        for (int i = 0; i < s1.length(); i++) {
            if (i % 2 == 0) {
                op1.append(s2);
            } else {
                op1.append(s1.charAt(i));
            }
        }
        results.add(op1.toString());
        int firstIndex = s1.indexOf(s2);
        int lastIndex = s1.lastIndexOf(s2);
        if (firstIndex != -1 && lastIndex != firstIndex) {
            StringBuilder op2 = new StringBuilder(s1);
            op2.replace(lastIndex, lastIndex + s2.length(), new StringBuilder(s2).reverse().toString());
            results.add(op2.toString());
        } else {
            results.add(s1 + s2);
        }
        if (firstIndex != -1 && lastIndex != firstIndex) {
            StringBuilder op3 = new StringBuilder(s1);
            op3.delete(firstIndex, firstIndex + s2.length());
            results.add(op3.toString());
        } else {
            results.add(s1);
        }
        int mid = (s2.length() + 1) / 2;
        String firstHalf = s2.substring(0, mid);
        String secondHalf = s2.substring(mid);
        results.add(firstHalf + s1 + secondHalf);
        Set<Character> s2Chars = new HashSet<>();
        for (char c : s2.toCharArray()) {
            s2Chars.add(c);
        }
        StringBuilder op5 = new StringBuilder();
        for (char c : s1.toCharArray()) {
            if (s2Chars.contains(c)) {
                op5.append('*');
            } else {
                op5.append(c);
            }
        }
        results.add(op5.toString());

        return results;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter S1:");
        String s1 = scanner.nextLine();
        System.out.println("Enter S2:");
        String s2 = scanner.nextLine();

        ArrayList<String> output = performOperations(s1, s2);
        System.out.println("Output:");
        for (String result : output) {
            System.out.println(result);
        }
    }
}