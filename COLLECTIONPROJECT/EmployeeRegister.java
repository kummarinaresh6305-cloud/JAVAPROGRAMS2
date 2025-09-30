package COLLECTIONPROJECT;
import java.util.*;
class Employees {
 private String firstName;
 private String lastName;
 private String mobile;
 private String email;
 private String address;

 public Employees(String firstName, String lastName, String mobile, String email, String address) {
     this.firstName = firstName;
     this.lastName = lastName;
     this.mobile = mobile;
     this.email = email;
     this.address = address;
 }

 public String getFirstName() { return firstName; }
 public String getLastName() { return lastName; }
 public String getMobile() { return mobile; }
 public String getEmail() { return email; }
 public String getAddress() { return address; }
}

public class EmployeeRegister {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     List<Employees> employeess = new ArrayList<>();

     System.out.println("Enter the Number of Employees");
     int n = sc.nextInt();
     sc.nextLine(); 

     for (int i = 1; i <= n; i++) {
         System.out.println("Enter Employee " + i + " Details:");
         System.out.print("Enter the Firstname: ");
         String firstName = sc.nextLine();

         System.out.print("Enter the Lastname: ");
         String lastName = sc.nextLine();

         System.out.print("Enter the Mobile: ");
         String mobile = sc.nextLine();

         System.out.print("Enter the Email: ");
         String email = sc.nextLine();

         System.out.print("Enter the Address: ");
         String address = sc.nextLine();

         employeess.add(new Employees(firstName, lastName, mobile, email, address));
     }
     employeess.sort(Comparator.comparing(Employees::getFirstName));

     System.out.println("\nEmployee List:");
     System.out.format("%-15s %-15s %-15s %-30s %-15s\n",
             "FirstName", "SecondName", "MobileNumber", "Email", "Address");

     for (Employees e : employeess) {
         System.out.format("%-15s %-15s %-15s %-30s %-15s\n",
                 e.getFirstName(), e.getLastName(), e.getMobile(), e.getEmail(), e.getAddress());
     }

     sc.close();
 }
}


