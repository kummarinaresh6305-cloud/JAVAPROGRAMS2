package animals;
public class forest {
	public static void main(String[] args) {
		Animal a = new Animal();
		a.eat();
		a.sleep();
		System.out.println(" ");
		birds b = new birds();
		b.eat();
		b.sleep();
		b.fly();
	}
}
