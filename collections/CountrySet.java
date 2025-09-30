package collections;
import java.util.HashSet;
public class CountrySet {
    HashSet<String> H1 = new HashSet<>();
    public HashSet<String> saveCountryNames(String countryName) {
        H1.add(countryName);
        return H1;
    }
    public String getCountry(String countryName) {
        for (String country : H1) {
            if (country.equalsIgnoreCase(countryName)) {
                return country;
            }
        }
        return null;
    }
    public static void main(String[] args) {
        CountrySet cs = new CountrySet();
        cs.saveCountryNames("India");
        cs.saveCountryNames("USA");
        cs.saveCountryNames("Japan");

        System.out.println("Country found: " + cs.getCountry("USA"));
        System.out.println("Country found: " + cs.getCountry("India"));
        System.out.println("Country found: " + cs.getCountry("Germany"));
    }
}