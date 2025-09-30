package FourWheeler;
public class FourWheelerTest {
	public static void main(String[] args) {
           Logan l = new Logan();
           System.out.println("Model Name         : " + l.getModelName());
   		   System.out.println("Registration number: " + l.getRegistrationNumber());
   		   System.out.println("Owener Name        : " + l.getOwnerName());
   		   System.out.println("Speed              : " + l.getspeed());
   		   l.gps();
   		   System.out.println();
           Ford f = new Ford();
           System.out.println("Model Name         : " + f.getModelName());
   		   System.out.println("Registration number: " + f.getRegistrationNumber());
   		   System.out.println("Owener Name        : " + f.getOwnerName());
   		   System.out.println("Speed              : " + f.getspeed());
   		   f.tempControl();        
	}
}
