package animals;

public class birds extends Animal {
          void eat()
          {
        	  super.eat();
        	  System.out.println("Birds are eating");
          }
          void sleep()
          {
        	  super.sleep();
        	  System.out.println("Birds are Sleeping");
          }
          void fly()
          {
        	  System.out.println("Birds are flying");
          }
}
