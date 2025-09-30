package numbers;

public class SumOfBigAndSmall {
	public static int main(int input1,int input2,int input3)
	{
		int h = 0;
		int g=input1%10;
		int d=input2%10;
		int f=input3%10;
	    int z = Math.min(g,Math.min(d, f));
	    int x = Math.max(g,Math.max(d, f));
	    int m = x-z;
	    h+=m;
	    g=(input1/10)%10;
		d=(input2/10)%10;
		f=(input3/10)%10;
		z = Math.min(g,Math.min(d, f));
	    x = Math.max(g,Math.max(d, f));
	    m = x-z;
	    h+=m*10;
	    g=(input1/100)%10;
		d=(input2/100)%10;
		f=(input3/100)%10;
		z = Math.min(g,Math.min(d, f));
	    x = Math.max(g,Math.max(d, f));
	    m = x-z;
	    h+=m*100;
	    g=(input1/1000)%10;
		d=(input2/1000)%10;
		f=(input3/1000)%10;
		z = Math.min(g,Math.min(d, f));
	    x = Math.max(g,Math.max(d, f));
	    m = x-z;
	    h+=m*1000;
	    return h;
	}

}
