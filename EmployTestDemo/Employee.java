package EmployTestDemo;
public class Employee extends Person {
       double salary;
       String Start_year;
       String NIN;
       Person name;
       Employee(double salary,String Start_year, String NIN , Person name)
       {
    	 this.salary = salary;
    	 this.Start_year=Start_year;
    	 this.NIN=NIN;
    	 this.name=name;
       }
       Employee(){}
       void setSalary(double salary)
       {
    	   this.salary = salary;
       }
       double getSalary()
       {
    	   return salary;
       }
       void setStart_year(String Start_year)
       {
    	   this.Start_year=Start_year;
       }
       String getStart_year()
       {
    	   return Start_year;
       }
       void setNIN(String NIN)
       {
    	   this.NIN=NIN;
       }
       String getNIN()
       {
    	   return NIN;
       }
       public void setEmpName(Person name)
       {
    	   this.name=name;
       }
       public Person getname()
       {
    	   return name;
       }
       public String toString()
       {
    	   return "Emp name : " + name.toString() + "\nEmp salary : " + salary + "\nYear of join : " + Start_year + "\nEmp NIN : " + NIN; 
       }
}
