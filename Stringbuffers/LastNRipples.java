package Stringbuffers;
import java.util.*;
public class LastNRipples {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("enter a string: ");
	String s = sc.next();
	System.out.print("Enter a number: ");
	int n = sc.nextInt();
		for(int j=0 ; j < n ; j++) {
	         for(int i= s.length()-n ; i < s.length(); i++)
	         {
	          	System.out.print(s.charAt(i));
	         }
	    }
		sc.close();
   }
}
