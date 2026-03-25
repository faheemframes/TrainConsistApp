import java.util.ArrayList;
import java.util.List;

/**
 * UC10: Count Total Seats in Train (reduce)
 * Key Concepts: map(), reduce(), method reference Integer::sum, stream aggregation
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
        bogies.add(new Bogie("Sleeper",     72));
        bogies.add(new Bogie("AC Chair",    56));
        bogies.add(new Bogie("First Class", 24));

        System.out.println("--------------------------------------------");
        System.out.println("         All Bogies                         ");
        System.out.println("--------------------------------------------");
        bogies.forEach(b -> System.out.println("  " + b));
        System.out.println();

        // UC10: map() extracts capacity, reduce() sums them
        int totalSeats = bogies.stream()
                .map(b -> b.capacity)
                .reduce(0, Integer::sum);

        System.out.println("--------------------------------------------");
        System.out.println("         Total Seating Capacity             ");
        System.out.println("--------------------------------------------");
        bogies.forEach(b ->
                System.out.println("  " + b.name + " : " + b.capacity + " seats"));
        System.out.println("--------------------------------------------");
        System.out.println("Total Seats : " + totalSeats);
        System.out.println("--------------------------------------------");
        System.out.println();
        System.out.println("Original list unchanged : " + bogies.size() + " bogies.");
        System.out.println("UC10 complete. Stream reduce aggregation demonstrated.");
        System.out.println();
    }
}