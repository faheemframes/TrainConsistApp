import java.util.LinkedList;

/**
 * UC4: Maintain Ordered Bogie IDs (LinkedList)
 * Key Concepts: LinkedList, addFirst(), addLast(), add(index), removeFirst(), removeLast()
 */
public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("============================================");
        System.out.println("    === Train Consist Management App ===    ");
        System.out.println("============================================");
        System.out.println();

        LinkedList<String> consist = new LinkedList<>();

        consist.addLast("Engine");
        consist.addLast("Sleeper");
        consist.addLast("AC");
        consist.addLast("Cargo");
        consist.addLast("Guard");

        System.out.println("--------------------------------------------");
        System.out.println("         Initial Train Consist              ");
        System.out.println("--------------------------------------------");
        System.out.println("Consist : " + consist);
        System.out.println();

        consist.add(2, "Pantry Car");
        System.out.println("--------------------------------------------");
        System.out.println("    After inserting Pantry Car at index 2   ");
        System.out.println("--------------------------------------------");
        System.out.println("Consist : " + consist);
        System.out.println();

        consist.removeFirst();
        consist.removeLast();
        System.out.println("--------------------------------------------");
        System.out.println("  After removing first and last bogies      ");
        System.out.println("--------------------------------------------");
        System.out.println("Consist      : " + consist);
        System.out.println("Total Bogies : " + consist.size());
        System.out.println("--------------------------------------------");
        System.out.println();
        System.out.println("UC4 complete. LinkedList operations demonstrated.");
        System.out.println();
    }
}