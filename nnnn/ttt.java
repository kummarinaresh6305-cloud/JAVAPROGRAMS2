package nnnn;
class yy{
	public float yyy(float... sss)
	{
		float[] f = sss;
		float c = 0;
		for(int i=0 ;i<f.length;i++)
		{
			c+=f[i];
		}
		return c/f.length;
	}
}
public class ttt {

	public static void main(String[] args) {
		
       yy y = new yy();
       System.out.println(y.yyy(1,2,3,4,5));
       
	}

}
