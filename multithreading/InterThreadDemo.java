package multithreading;
class ThreadSum extends Thread{
	int sum;
	public void run() {
		for(int i=1 ; i<=100 ; i++)
		{
			sum+=i;
		}
		 synchronized(this) {
		notify();}
	}
}
public class InterThreadDemo {
	public static void main(String[] args) throws InterruptedException {
     ThreadSum t = new ThreadSum();
     t.start();
     synchronized(t) {
     t.wait();}
     System.out.println(t.sum);
	}

}

//interthread communication 
//wait(),notify(),notifyAll() use  synchronized() or IlligalMonitoringStateException 
