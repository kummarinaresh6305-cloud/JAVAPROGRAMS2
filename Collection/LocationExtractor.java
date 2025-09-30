package Collection;
import java.util.*;
import java.util.function.Function;
class Employ{
    int id;
    String name;
    String location;
    double salary;
    Employ(int id, String name, String location, double salary) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.salary = salary;
    }
}
public class LocationExtractor {
    public static void main(String[] args) {
        List<Employ> employee = Arrays.asList(
            new Employ(1, "Amit", "Delhi", 12000),
            new Employ(2, "Ravi", "Mumbai", 15000),
            new Employ(3, "Sneha", "Chennai", 18000),
            new Employ(4, "John", "Kolkata", 11000),
            new Employ(5, "Sara", "Hyderabad", 13000)
        );
        Function<Employee, String> getLocation = emp -> emp.location;
        List<String> locations = new ArrayList<>();

        for (Employ emp : employee) {
            locations.add(emp.location);
        }
        System.out.println("Locations: " + locations);
    }
}
