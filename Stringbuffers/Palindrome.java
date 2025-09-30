package Stringbuffers;
import java.util.*;
public class Palindrome {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s1 = sc.next();
		StringBuffer sb = new StringBuffer(s1);
		sb.reverse();
		String s2 = sb.toString();
		if(s1.equalsIgnoreCase(s2))
		{
			System.out.print("Palindrome");
		}
		else
		{
			System.out.print("Not Palindrome");
		}
	}
}
