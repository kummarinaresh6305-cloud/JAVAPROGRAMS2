package WrapperClasses;
class Employee implements Cloneable {
    int id;
    String name;
    String department;

    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Department: " + department);
    }
}
public class Main {
    public static void main(String[] args) {
        try {            
            Employee emp1 = new Employee(101, "Alice", "HR");
            Employee emp2 = (Employee) emp1.clone();
            emp1.name = "Bob";
            emp1.department = "Finance";
            System.out.println("Original Employee:");
            emp1.display();
            System.out.println("Cloned Employee:");
            emp2.display();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
    }
}