package Stringbuffers;
import java.util.*;
public class X_Start_End {
	public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         String s = sc.next();
         if(s.charAt(0)=='x' && s.charAt(s.length()-1)=='x')
    	 {
             for(int i=0 ; i < s.length() ; i++)
             {
        	       if(i==0 || i == s.length()-1)
        	    	   continue;
              	 System.out.print(s.charAt(i));
        	 
             }
    	 }
         else
        	 System.out.print(s);
	}
}
