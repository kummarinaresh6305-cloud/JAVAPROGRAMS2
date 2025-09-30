package Stringbuffers;
import java.util.*;
public class StringCross {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s1 = sc.next();
		String s2 = sc.next();
		for(int i=0; i < s1.length() || i < s2.length() ; i++)
		{
			if(i < s1.length())
	         		System.out.print(s1.charAt(i));
			if(i < s2.length())
			        System.out.print(s2.charAt(i));
		}
	}
}
