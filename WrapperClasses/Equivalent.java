package WrapperClasses;
import java.util.*;
public class Equivalent {

	public static void main(String[] args) {
		int a = Integer.parseInt(args[0]);
		System.out.println("Given Number: "+a);
		System.out.println("Binary Equivalent: "+Integer.toBinaryString(a));
		System.out.println("Octal Equivalent: "+Integer.toOctalString(a));
		System.out.println("Hexagonal Equivalent: "+Integer.toHexString(a));

	}

}
