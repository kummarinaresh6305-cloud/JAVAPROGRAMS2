package collections;
import java.util.*;
public class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet<String> treeSet = new TreeSet<>();
        treeSet.add("Apple");
        treeSet.add("Banana");
        treeSet.add("Mango");
        treeSet.add("Orange");
        System.out.println("Reversed TreeSet:");
        Iterator<String> descIterator = treeSet.descendingIterator();
        while (descIterator.hasNext()) {
            System.out.println(descIterator.next());
        }
        System.out.println("\nIterating TreeSet:");
        Iterator<String> iterator = treeSet.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        String search = "Mango";
        if (treeSet.contains(search)) {
            System.out.println("\n" + search + " exists in the TreeSet.");
        } else {
            System.out.println("\n" + search + " does not exist in the TreeSet.");
        }
    }
}
