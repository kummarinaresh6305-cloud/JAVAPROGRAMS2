package shapes;

public class ShapeDemo {
	public static void main(String[] args) {
	    Shape c = new Circle();
	    c.Draw();
	    c.Erase();
	    Shape t = new Triangle();
	    System.out.println("");
	    t.Draw();
	    t.Erase();
	    System.out.println("");
	    Shape s = new Square();
	    s.Draw();
	    s.Erase();
	}
}
