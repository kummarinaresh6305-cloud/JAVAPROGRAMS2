package Twowheelers;
public class Honda extends com.automobile.Vehicle{
	public String getModelName() {
		return "HONDA";
	}
	public String getRegistrationNumber() {
		return "646AT564XE";
	}
	public String getOwnerName() {
		return "NARESH";
	}
	public int getSpeed()
	{
		return 60;
	}
	public void cdPlayer()
	{
		System.out.println("Play CD Player");
	}
}
