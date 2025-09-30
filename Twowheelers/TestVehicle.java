package Twowheelers;
public class TestVehicle {
	public static  void main(String[] args) {
		Hero he = new Hero();
		System.out.println("Model Name         : " + he.getModelName());
		System.out.println("Registration number: " + he.getRegistrationNumber());
		System.out.println("Owener Name        : " + he.getOwnerName());
		System.out.println("Speed              : " + he.getSpeed());
		he.radio();
		System.out.println();
		Honda ho = new Honda();
		System.out.println("Model Name         : " + ho.getModelName());
		System.out.println("Registration number: " + ho.getRegistrationNumber());
		System.out.println("Owener Name        : " + ho.getOwnerName());
		System.out.println("Speed              : " + ho.getSpeed());
		ho.cdPlayer();
	}
}
