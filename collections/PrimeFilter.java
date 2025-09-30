package collections;
import java.util.*;
import java.util.stream.*;
public class PrimeFilter {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        Random rand = new Random();
        for (int i = 0; i < 25; i++) {
            al.add(rand.nextInt(100) + 1);
        }
        System.out.println("Original List:");
        System.out.println(al);
        System.out.println("\nPrime Numbers:");
        al.stream().filter(n -> isPrime(n)).forEach(System.out::println);
    }
    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        return IntStream.rangeClosed(2, (int)Math.sqrt(num)).noneMatch(i -> num % i == 0);
    }
}
