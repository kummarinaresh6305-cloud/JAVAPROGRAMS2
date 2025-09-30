package Stringbuffers;
import java.util.*;
public class Small_Big_Small {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.next();
        String s2 = sc.next();
        if(s1.length() > s2.length())
        	System.out.print(s2+s1+s2);
        else
        	System.out.print(s1+s2+s1);
	}
}
