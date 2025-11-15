import java.util.HashMap;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        HashSet<String> countries = new HashSet<>();

        countries.add("USA");
        countries.add("Canada");
        countries.add("france");
        countries.add("japan");
        countries.add("Australia");


        for (String country : countries){
            System.out.println(country);
        }
    }
}