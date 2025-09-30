package collections;
import java.util.*;
public class HashMapCheck {
    public static void main(String[] args) {
        HashMap<String, String> map = new HashMap<>();
        map.put("India", "Delhi");
        map.put("USA", "Washington");
        map.put("Japan", "Tokyo");
        String keyToCheck = "USA";
        String valueToCheck = "Tokyo";
        System.out.println("Key '" + keyToCheck + "' exists: " + map.containsKey(keyToCheck));
        System.out.println("Value '" + valueToCheck + "' exists: " + map.containsValue(valueToCheck));
    }
}