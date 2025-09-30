package multithreading;
class Threadx extends Thread
{
	public void run()
	{
		Thread t = Thread.currentThread();
		t.setName("Threadx");
		for(int i=1 ;i <=10 ; i++)
		{
			System.out.println(t.getName()+": "+i);
			try {
				t.sleep(1000);//1000 millisecond(1 sec)
			} catch (InterruptedException e) {
				e.printStackTrace();//sleep should definately have a try/catch block
			}
		}
	}
}
class Thready extends Thread
{
	public void run()
	{
		Thread t = Thread.currentThread();
		t.setName("Thready");
		for(int i=10 ;i >=1 ; i--)
		{
			System.out.println(t.getName()+": "+i);
			try {
				t.sleep(10000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}
public class multiThread {
	public static void main(String[] args) {
		Threadx t =new Threadx();
		t.start();
		Thready t1 = new Thready();
		t1.start();//if used two tymes it shows illigalthreadexception
	}
}
