package collections;
import java.util.*;
public class EmployeeVectorDemo {
    public static void main(String[] args) {
        Vector<Employees> employee = new Vector<>();
        employee.add(new Employees(101, "Alice", 50000));
        employee.add(new Employees(102, "Bob", 60000));
        employee.add(new Employees(103, "Charlie", 55000));
        System.out.println("Using Iterator:");
        Iterator<Employees> iterator = employee.iterator();
        while (iterator.hasNext()) {
            iterator.next().display();
        }
        System.out.println("\nUsing Enumeration:");
        Enumeration<Employees> enumeration = employee.elements();
        while (enumeration.hasMoreElements()) {
            enumeration.nextElement().display();
        }
    }
}