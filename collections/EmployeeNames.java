package collections;
import java.util.HashSet;
import java.util.Iterator;
public class EmployeeNames {
    public static void main(String[] args) {
        HashSet<String> employeeNames = new HashSet<>();
        employeeNames.add("Alice");
        employeeNames.add("Bob");
        employeeNames.add("Charlie");
        Iterator<String> iterator = employeeNames.iterator();
        System.out.println("Employee Names:");
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}