package Stringbuffers;
import java.util.*;
public class Even_Odd {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
	    if(s.length()%2==0)
	    {
	    	for(int i=0 ; i < s.length() ; i++)
	    	{
	    		if(i == s.length()/2)
	    			break;
	    		System.out.print(s.charAt(i));
	    	}
	    }
	    else
	    {
	    	System.out.print("null");
	    }
	}
}
