package Stringbuffers;
import java.util.*;
public class Asterisk {
	public static void main(String[] args) {
         Scanner sc =new Scanner(System.in);
         String s = sc.next();
         int a = s.indexOf('*');
      	
         if(a!=-1) {
         for(int i=0 ; i < s.length() ; i++)
         {
        	 if(i==(a-1) ||i==a|| i==(a+1))
        		 continue;
        	 System.out.print(s.charAt(i));
         }
         }
         else
             System.out.print(s);
	}
}
