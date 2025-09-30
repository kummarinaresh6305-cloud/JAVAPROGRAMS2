package interfaces;
public class TestDemo {
	public static void main(String[] args) {
		Test t1 = (i,j,k) -> (i + j + k);
		System.out.println("ADDITION: "+t1.myFunction(2, 2, 3));
		Test t2 = (i,j,k) -> (i * j * k);
		System.out.println("MULTIPLICATION: "+t2.myFunction(2, 2, 3));
	}
}
