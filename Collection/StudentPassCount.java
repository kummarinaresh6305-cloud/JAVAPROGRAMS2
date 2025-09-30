package Collection;
import java.util.ArrayList;
import java.util.List;
class Student {
    int rollNo;
    String name;
    int mark;
    Student(int rollNo, String name, int mark) {
        this.rollNo = rollNo;
        this.name = name;
        this.mark = mark;
    }
}
public class StudentPassCount {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student(1, "Anjali", 45));
        students.add(new Student(2, "Ravi", 67));
        students.add(new Student(3, "Meena", 52));
        students.add(new Student(4, "Karan", 38));
        students.add(new Student(5, "Sneha", 90));

        long passCount = students.stream()
            .filter(s -> s.mark >= 50)
            .count();

        System.out.println("Number of students who cleared the test: " + passCount);
    }
}