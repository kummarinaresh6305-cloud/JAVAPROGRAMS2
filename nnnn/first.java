package nnnn;

public class first {

	public static void main(String[] args) {
		int d=99999;
		int e=0;
		int f=0;
        for(int i=d;i>0;i=i/10)
        {
        	e+=i%10;
        }
        if(e>=10)
        {
        	
        	for(int i=e;i>0;i=i/10)
            {
            	f+=i%10;
            }	
        	System.out.print(f);
        }
        else
        System.out.print(e);
	}

}
