import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * UC9: Group Bogies by Type (Collectors.groupingBy)
 * Key Concepts: groupingBy(), Stream pipeline, Map output, lambda classification
 */
public class TrainConsistApp {

    static class Bogie {
        String name;
        String type;
        int capacity;

        Bogie(String name, String type, int capacity) {
            this.name     = name;
            this.type     = type;
            this.capacity = capacity;
        }

        @Override
        public String toString() {
            return name + " (capacity=" + capacity + ")";
        }
    }

    public static void main(String[] args) {

        System.out.println("============================================");
        System.out.println("    === Train Consist Management App ===    ");
        System.out.println("============================================");
        System.out.println();

        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper 1",     "Sleeper",     72));
        bogies.add(new Bogie("Sleeper 2",     "Sleeper",     72));
        bogies.add(new Bogie("AC Chair 1",    "AC Chair",    56));
        bogies.add(new Bogie("First Class 1", "First Class", 24));

        System.out.println("--------------------------------------------");
        System.out.println("         All Bogies                         ");
        System.out.println("--------------------------------------------");
        bogies.forEach(b -> System.out.println("  " + b));
        System.out.println();

        // UC9: Group by type using Collectors.groupingBy
        Map<String, List<Bogie>> grouped = bogies.stream()
                .collect(Collectors.groupingBy(b -> b.type));

        System.out.println("--------------------------------------------");
        System.out.println("         Bogies Grouped by Type             ");
        System.out.println("--------------------------------------------");
        for (Map.Entry<String, List<Bogie>> entry : grouped.entrySet()) {
            System.out.println("Type : " + entry.getKey());
            entry.getValue().forEach(b -> System.out.println("   -> " + b));
        }
        System.out.println("--------------------------------------------");
        System.out.println("Total Groups : " + grouped.size());
        System.out.println();
        System.out.println("Original list unchanged : " + bogies.size() + " bogies.");
        System.out.println("UC9 complete. groupingBy collector demonstrated.");
        System.out.println();
    }
}