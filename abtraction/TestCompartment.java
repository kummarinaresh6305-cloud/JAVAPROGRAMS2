package abtraction;
import java.util.*;
public class TestCompartment {
	public static void main(String[] args) {
		String[] c = new String[10];
		int count = 0;
		while(count <= 9)
		{
			int i = (int) (Math.random()*10);
			if(i >= 1 && i <= 4)
			{
				switch(i)
				{
				    case 1: 
				    {
					    Compartment c1 = new FirstClass();
					    c[count]=c1.notice();
					    count++;
					    break;
				    }
				    case 2: 
				    {
					    Compartment c1 = new General();
					    c[count]=c1.notice();
					    count++;
					    break;
				    }
				    case 4: 
				    {
					    Compartment c1 = new Ladies();
					    c[count]=c1.notice();
					    count++;
					    break;
				    }
				    case 3: 
				    {
					    Compartment c1 = new Luggage();
					    c[count]=c1.notice();
					    count++;
					    break;
				    }
				}
			}
		}
		for(int j=0 ; j < c.length ; j++)
		{
			System.out.println(c[j]);
		}
	}
}
