package collections;
public class TestEmployee {
    public static void main(String[] args) {
        EmployeeDB db = new EmployeeDB();
        Employee e1 = new Employee(101, "Alice", "alice@example.com", "Female", 50000f);
        Employee e2 = new Employee(102, "Bob", "bob@example.com", "Male", 60000f);
        db.addEmployee(e1);
        db.addEmployee(e2);
        e1.getEmployeeDetails();
        System.out.println(db.showPaySlip(101));
        db.deleteEmployee(102);
        System.out.println(db.showPaySlip(102));
    }
}