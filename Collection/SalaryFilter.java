package Collection;
import java.util.*;
import java.util.function.Predicate;

class Emp {
    private int id;
    private String name;
    private double salary;

    public Emp(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String getName() { return name; }
    public double getSalary() { return salary; }
}

public class SalaryFilter {
    public static void main(String[] args) {
        List<Emp> employees = Arrays.asList(
            new Emp(1, "Amit", 9000),
            new Emp(2, "Ravi", 12000),
            new Emp(3, "Sneha", 8000),
            new Emp(4, "John", 9500),
            new Emp(5, "Sara", 15000)
        );

        Predicate<Emp> lowSalary = emp -> emp.getSalary() < 10000;

        for (Emp emp : employees) {
            if (lowSalary.test(emp)) {
                System.out.println(emp.getName());
            }
        }
    }
}
