import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * UC7: Sort Bogies by Capacity (Comparator)
 * Key Concepts: Bogie class, Comparator, comparingInt(), sort(), lambda expressions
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
        System.out.println("         Bogies Before Sorting              ");
        System.out.println("--------------------------------------------");
        bogies.forEach(b -> System.out.println("  " + b));
        System.out.println();

        // Sort ascending by capacity using Comparator
        bogies.sort(Comparator.comparingInt(b -> b.capacity));

        System.out.println("--------------------------------------------");
        System.out.println("    Bogies Sorted by Capacity (Ascending)   ");
        System.out.println("--------------------------------------------");
        bogies.forEach(b -> System.out.println("  " + b));
        System.out.println("--------------------------------------------");
        System.out.println();
        System.out.println("UC7 complete. Comparator sorting demonstrated.");
        System.out.println();
    }
}