package Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
class Employee{
    int empNo;
    String name;
    int age;
    String location;

    Employee(int empNo, String name, String location, int age) {
        this.empNo = empNo;
        this.name = name;
        this.age = age;
        this.location = location;
    }
    public String toString() {
        return empNo + " - " + name + " - " + age + " - " + location;
    }
}
public class EmployeeFilter {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Amit", "Pune", 30));
        employees.add(new Employee(102, "Neha", "Mumbai", 28));
        employees.add(new Employee(103, "Raj", "Pune", 35));
        employees.add(new Employee(104, "Sara", "Delhi", 26));
        employees.add(new Employee(105, "Vikram", "Pune", 32));

        List<Employee> puneEmployees = employees.stream()
            .filter(e -> e.location.equalsIgnoreCase("Pune"))
            .collect(Collectors.toList());

        System.out.println("Employees from Pune:");
        puneEmployees.forEach(System.out::println);
    }
}
