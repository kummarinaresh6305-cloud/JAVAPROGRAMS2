package collections;
import java.util.*;
public class Array { 
	public static void main(String[] args) {
		int[] a = {1,2,36,33,3,4,5,6,7,8};
		System.out.print("{");
		for(int i=0 ; i < a.length;i++) {
			if(i == a.length-1)      
		       System.out.print(a[i]+"}");
			else
				 System.out.print(a[i]+",");
		}
		System.out.println();
		List al = new LinkedList();
		al.add("apple");
		al.add(23);
		System.out.println(al);
	}
}
