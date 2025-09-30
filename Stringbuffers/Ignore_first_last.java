package Stringbuffers;
import java.util.*;
public class Ignore_first_last {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
        for(int i=0 ; i < s.length() ; i++)
        {
        	if(i==0 || i==s.length()-1)
        	{
        		continue;
        	}
        	System.out.print(s.charAt(i));
        }
	}
}
