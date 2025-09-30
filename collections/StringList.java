package collections;
import java.util.ArrayList;
import java.util.Iterator;
public class StringList {
    public static void main(String[] args) {
        ArrayList<String> strings = new ArrayList<>();
        strings.add("Java");
        strings.add("Python");
        strings.add("C++");

        printAll(strings);
    }
    public static void printAll(ArrayList<String> list) {
        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}