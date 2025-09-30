package OOPSDEMO;

public class first {
	String name;
	int rno;
	String branch;
	public void display()
	{
		System.out.println("Name: "+name+"\nRoll no: "+rno+"\nBranch:  "+branch);
	}
	public static void main(String[] args) {
		first f = new first();
		f.name="naresh";
		f.rno=10;
		f.branch="ECE";
		f.display();
	}
}
