import java.util.*;

public class TestCollection{

    @SuppressWarnings("unchecked")

    public static void main(String[] args){

        ArrayList<String> collection1 = new ArrayList<>();

        // Add Elements
        collection1.add("Newyork");
        collection1.add("Atlanta");
        collection1.add("Dallas");
        collection1.add("Madison");

        System.out.println("A list of cities contained in collection1:");
        System.out.println(collection1);

        // Contains
        System.out.println("\nIs Dallas in collection1? ");
        System.out.println(collection1.contains("Dallas"));

        // Size
        collection1.remove("Dallas");
        System.out.println("\n" + collection1.size() +
            " cities in collection1");

        Collection<String> collection2 = new ArrayList<>();
        collection2.add("Seattle");
        collection2.add("Portland");
        collection2.add("Los Angeles");
        collection2.add("Atlanta");

        System.out.println("\nCities in collection2: ");
        System.out.println(collection2);


        // clone & addAll
        ArrayList<String> c1 = (ArrayList<String>) (collection1.clone());
        c1.addAll(collection2);
        System.out.println("\nCities in collection1 or collection2:");
        System.out.println(c1);


        // retainAll
        c1 = (ArrayList<String>) (collection1.clone());
        c1.retainAll(collection2);
        System.out.println("\nCities in collection1 and collection2");
        System.out.println(c1);

        // removeAll
        c1 = (ArrayList<String>) (collection1.clone());
        c1.removeAll(collection2);
        System.out.println("\nCities in collection1 but not in collection2:");
        System.out.println(c1);
    }
}
