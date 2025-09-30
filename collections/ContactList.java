package collections;
import java.util.*;
public class ContactList {
    public static void main(String[] args) {
        HashMap<String, String> contacts = new HashMap<>();
        contacts.put("Alice", "9876543210");
        contacts.put("Bob", "9123456780");
        contacts.put("Charlie", "9988776655");
        System.out.println("Contact List:");
        Iterator<Map.Entry<String, String>> iterator = contacts.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, String> entry = iterator.next();
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }
}