package WrapperClasses;
import java.util.*;
public class BinaryRepresentation {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number between 1 t0 255");
		int a = sc.nextInt();
		String binary = String.format("%8s", Integer.toBinaryString(a)).replace(' ', '0');
		System.out.println(binary);	
	}
}
