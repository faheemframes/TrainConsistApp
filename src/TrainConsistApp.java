import java.util.HashMap;
import java.util.Map;

/**
 * UC6: Map Bogie to Capacity (HashMap)
 * Key Concepts: HashMap, Map interface, put(), entrySet(), key-value association
 */
public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("============================================");
        System.out.println("    === Train Consist Management App ===    ");
        System.out.println("============================================");
        System.out.println();

        // UC6: HashMap maps bogie name -> seating capacity
        Map<String, Integer> bogieCapacity = new HashMap<>();

        bogieCapacity.put("Sleeper",     72);
        bogieCapacity.put("AC Chair",    56);
        bogieCapacity.put("First Class", 24);

        System.out.println("--------------------------------------------");
        System.out.println("         Bogie Capacity Mapping             ");
        System.out.println("--------------------------------------------");
        for (Map.Entry<String, Integer> entry : bogieCapacity.entrySet()) {
            System.out.println("Bogie : " + entry.getKey()
                    + "  |  Capacity : " + entry.getValue());
        }
        System.out.println("--------------------------------------------");
        System.out.println("Total Bogie Types : " + bogieCapacity.size());
        System.out.println();
        System.out.println("UC6 complete. HashMap key-value mapping demonstrated.");
        System.out.println();
    }
}