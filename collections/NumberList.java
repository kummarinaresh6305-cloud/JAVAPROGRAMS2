package collections;
import java.util.ArrayList;
public class NumberList {
    public static void main(String[] args) {
        ArrayList<Number> numbers = new ArrayList<>();
        numbers.add(10);       
        numbers.add(15.5f);    
        numbers.add(20.75);    
        for (Number num : numbers) {
            System.out.println(num);
        }
    }
}