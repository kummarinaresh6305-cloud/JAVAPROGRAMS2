package multithreading;
class MyThread extends Thread
{
	public void run()
	{
		//System.out.println("I am a thread");
		Thread t = Thread.currentThread();//Thread[#26,Thread-0,5,main]
		System.out.println(t);
		t.setName("NARESH");	
		System.out.println(t.getName());
		t.setPriority(1);
		//if priority <1 or >10 it will throw IllegalArgumentException
		// it is a unchecked exception
		System.out.println(t);
		System.out.println(t.getPriority());
	}
}
public class ThreadDemo {
	public static void main(String[] args) {
		MyThread t = new MyThread();
		t.start();//creates a thread and invokes run()
		
	}
}


//ETHODS of thread class

//-Thread currentThread()
//- void start()
//-void setName(String)
//-String getName()
//-void setPriority(int);
//-int getPriority();
//-String toString();
//-void sleep(long);
//-
//
//                   Thread[#26,Thread-0,5,main]
//#26 --> Thread number
//Thread-0 --> Name of the thread
//5 --> Thread priority
//main --> thread group