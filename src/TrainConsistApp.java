import java.util.LinkedHashSet;
import java.util.Set;

/**
 * UC5: Preserve Insertion Order of Bogies (LinkedHashSet)
 * Key Concepts: LinkedHashSet, Set interface, insertion order, deduplication
 */
public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("============================================");
        System.out.println("    === Train Consist Management App ===    ");
        System.out.println("============================================");
        System.out.println();

        // UC5: LinkedHashSet — unique AND ordered
        Set<String> formation = new LinkedHashSet<>();

        formation.add("Engine");
        formation.add("Sleeper");
        formation.add("Cargo");
        formation.add("Guard");
        formation.add("Sleeper"); // duplicate — ignored, order preserved

        System.out.println("--------------------------------------------");
        System.out.println("         Train Formation (Ordered)          ");
        System.out.println("--------------------------------------------");
        System.out.println("Formation    : " + formation);
        System.out.println("Total Bogies : " + formation.size());
        System.out.println("--------------------------------------------");
        System.out.println();
        System.out.println("Insertion order preserved. Duplicates removed.");
        System.out.println();
    }
}