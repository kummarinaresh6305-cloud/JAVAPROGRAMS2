package Stringbuffers;
import java.util.*;
public class StringConcat {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s1 = sc.next().toLowerCase();
		String s2 = sc.next().toLowerCase();
		String s3 = "";
		if(s1.charAt(s1.length()-1) == s2.charAt(0))
		{
			StringBuffer sb = new StringBuffer(s2);
			sb.deleteCharAt(0);
			s2 = sb.toString();
			s1 = s1 + s2;
		}
		System.out.print(s1);
	}
}
