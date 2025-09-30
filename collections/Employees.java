package collections;
public class Employees {
    int empId;
    String name;
    float salary;
    public Employees(int empId, String name, float salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }
    public void display() {
        System.out.println("ID: " + empId + ", Name: " + name + ", Salary: ₹" + salary);
    }
}