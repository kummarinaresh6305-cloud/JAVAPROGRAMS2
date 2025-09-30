package EmployTestDemo;

public class TestEmployee {
	public static void main(String[] args) {
		//method 1 by using setters and getters
		Employee e = new Employee();
		e.setName("NARESH");
		e.setSalary(25000);
		e.setStart_year("01/06/2024");
		e.setNIN("225A6331E");
		System.out.println("Emp name    : "+e.getName());
		System.out.println("Emp salary  : "+e.getSalary());
		System.out.println("Year of join: "+e.getStart_year());
		System.out.println("Emp NIN     : "+e.getNIN());
		System.out.println();
		//method 2 using constructors
		Person p = new Person("NAGESG");
		Employee e1 = new Employee(30000,"01/01/2025","225A6444E",p);
		System.out.println(e1);
	}
}
