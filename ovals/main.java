package ovals;
import java.util.*;
public class main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int i = sc.nextInt();
		String[] s = new String[i];
		for(int k=0 ; k <i ; k++)
		{
			s[k]=sc.next();
		}
		FirstLastOval m = new FirstLastOval();
		String c=m.main(i, s);
		System.out.println(c);
	}

}
