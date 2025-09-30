package collections;
import java.util.*;
public class PropertiesDemo {
    public static void main(String[] args) {
        Properties prop = new Properties();
        prop.setProperty("Java", "James Gosling");
        prop.setProperty("Python", "Guido van Rossum");
        prop.setProperty("C++", "Bjarne Stroustrup");
        System.out.println("Programming Languages and Creators:");
        for (String key : prop.stringPropertyNames()) {
            System.out.println(key + " → " + prop.getProperty(key));
        }
    }
}
