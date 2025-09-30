package collections;
import java.util.TreeSet;
public class CountryTreeSet {
    TreeSet<String> countries = new TreeSet<>();
    public TreeSet<String> saveCountryNames(String countryName) {
        countries.add(countryName);
        return countries;
    }
    public String getCountry(String countryName) {
        for (String country : countries) {
            if (country.equalsIgnoreCase(countryName)) {
                return country;
            }
        }
        return null;
    }
    public static void main(String[] args) {
        CountryTreeSet cts = new CountryTreeSet();
        cts.saveCountryNames("India");
        cts.saveCountryNames("Canada");
        cts.saveCountryNames("Brazil");
        System.out.println("Country found: " + cts.getCountry("India"));
        System.out.println("Country found: " + cts.getCountry("Canada"));
        System.out.println("Country found: " + cts.getCountry("Germany")); 
    }
}
