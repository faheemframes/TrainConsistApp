import java.util.ArrayList;
import java.util.List;

public class TrainConsistApp {

    public static void main(String[] args) {

        // UC2: Create ArrayList for passenger bogies
        List<String> bogies = new ArrayList<>();

        // Step 1: add() — insert bogies
        bogies.add("Sleeper");
        bogies.add("AC Chair");
        bogies.add("First Class");
        System.out.println("Consist      : " + bogies);
        System.out.println("Total Bogies : " + bogies.size());

        // Step 2: remove() — detach AC Chair
        bogies.remove("AC Chair");
        System.out.println("Consist      : " + bogies);
        System.out.println("Total Bogies : " + bogies.size());

        // Step 3: contains() — check existence
        System.out.println("Contains Sleeper  : " + bogies.contains("Sleeper"));
        System.out.println("Contains AC Chair : " + bogies.contains("AC Chair"));

        // Step 4: Final state
        System.out.println("Final Consist : " + bogies);
        System.out.println("Total Bogies  : " + bogies.size());
    }
}