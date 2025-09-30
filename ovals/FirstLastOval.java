package ovals;

public class FirstLastOval{
	
        public static String main(int input1,String[] input2)
        {
        	String s = "";
        	for(int k=0 ; k < input1 ; k++)
        	{
        		if(input2[k].charAt(0)=='A'||input2[k].charAt(0)=='E'||input2[k].charAt(0)=='I'||input2[k].charAt(0)=='O'||input2[k].charAt(0)=='U'||input2[k].charAt(0)=='a'||input2[k].charAt(0)=='e'||input2[k].charAt(0)=='i'||input2[k].charAt(0)=='o'||input2[k].charAt(0)=='u')
        		{
        			int i =input2[k].length(); 
        			if(input2[k].charAt(i-1)=='A'||input2[k].charAt(i-1)=='E'||input2[k].charAt(i-1)=='I'||input2[k].charAt(i-1)=='O'||input2[k].charAt(i-1)=='U'||input2[k].charAt(i-1)=='a'||input2[k].charAt(i-1)=='e'||input2[k].charAt(i-1)=='i'||input2[k].charAt(i-1)=='o'||input2[k].charAt(i-1)=='u')
        			   s=s+input2[k];
        		}
        	}
        	return s;
        }
}
