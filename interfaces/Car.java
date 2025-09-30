package interfaces;
public class Car implements Vehicle,FourWheeler{
	public void message() {
		Vehicle.super.message();
	}
}
