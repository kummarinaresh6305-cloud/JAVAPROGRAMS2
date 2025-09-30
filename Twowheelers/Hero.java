package Twowheelers;
import com.*;
public class Hero extends com.automobile.Vehicle {
	public String getModelName() {
		return "HIRO";
	}
	public String getRegistrationNumber() {
		return "1546A45XT";
	}
	public String getOwnerName() {
		return "NAGESH";
	}  
	public int getSpeed()
	{
		return 50;
	}
	public void radio()
	{
		System.out.println("Play radio");
	}

}
