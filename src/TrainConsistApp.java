import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * UC8: Filter Passenger Bogies Using Streams
 * Key Concepts: Stream API, stream(), filter(), lambda, collect(), toList()
 */
public class TrainConsistApp {

    static class Bogie {
        String name;
        int capacity;

        Bogie(String name, int capacity) {
            this.name     = name;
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
        bogies.add(new Bogie("AC Chair",    56));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("Sleeper",     72));

        System.out.println("--------------------------------------------");
        System.out.println("         All Bogies                         ");
        System.out.println("--------------------------------------------");
        bogies.forEach(b -> System.out.println("  " + b));
        System.out.println();

        // UC8: Filter bogies with capacity > 60 using Stream
        List<Bogie> highCapacity = bogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());

        System.out.println("--------------------------------------------");
        System.out.println("    Bogies with Capacity > 60 (Filtered)    ");
        System.out.println("--------------------------------------------");
        highCapacity.forEach(b -> System.out.println("  " + b));
        System.out.println("Total Filtered : " + highCapacity.size());
        System.out.println("--------------------------------------------");
        System.out.println();
        System.out.println("Original list size unchanged : " + bogies.size());
        System.out.println("UC8 complete. Stream filter demonstrated.");
        System.out.println();
    }
}