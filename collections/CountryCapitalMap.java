package collections;
import java.util.*;
public class CountryCapitalMap {
    HashMap<String, String> M1 = new HashMap<>();
    public HashMap<String, String> saveCountryCapital(String countryName, String capital) {
        M1.put(countryName, capital);
        return M1;
    }
    public String getCapital(String countryName) {
        return M1.get(countryName);
    }
    public String getCountry(String capitalName) {
        for (Map.Entry<String, String> entry : M1.entrySet()) {
            if (entry.getValue().equalsIgnoreCase(capitalName)) {
                return entry.getKey();
            }
        }
        return null;
    }
    public HashMap<String, String> reverseMap() {
        HashMap<String, String> M2 = new HashMap<>();
        for (Map.Entry<String, String> entry : M1.entrySet()) {
            M2.put(entry.getValue(), entry.getKey());
        }
        return M2;
    }
    public ArrayList<String> getCountryList() {
        return new ArrayList<>(M1.keySet());
    }

    public static void main(String[] args) {
        CountryCapitalMap map = new CountryCapitalMap();
        map.saveCountryCapital("India", "Delhi");
        map.saveCountryCapital("Japan", "Tokyo");
        map.saveCountryCapital("France", "Paris");

        System.out.println("Capital of Japan: " + map.getCapital("Japan"));
        System.out.println("Country with capital 'Delhi': " + map.getCountry("Delhi"));

        System.out.println("\nReversed Map:");
        HashMap<String, String> reversed = map.reverseMap();
        for (Map.Entry<String, String> entry : reversed.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }

        System.out.println("\nList of Countries:");
        ArrayList<String> countries = map.getCountryList();
        for (String country : countries) {
            System.out.println(country);
        }
    }
}