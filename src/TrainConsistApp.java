import java.util.HashSet;
import java.util.Set;

/**
 * UC3: Track Unique Bogie IDs (Set - HashSet)
 * Key Concepts: HashSet, Set interface, add(), automatic deduplication
 */
public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("============================================");
        System.out.println("    === Train Consist Management App ===    ");
        System.out.println("============================================");
        System.out.println();

        // UC3: HashSet enforces uniqueness of bogie IDs
        Set<String> bogieIds = new HashSet<>();

        // Adding bogie IDs — including intentional duplicates
        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG103");
        bogieIds.add("BG101"); // duplicate — will be ignored
        bogieIds.add("BG102"); // duplicate — will be ignored

        System.out.println("--------------------------------------------");
        System.out.println("         Bogie ID Registration              ");
        System.out.println("--------------------------------------------");
        System.out.println("Registered IDs : " + bogieIds);
        System.out.println("Total Unique   : " + bogieIds.size());
        System.out.println("--------------------------------------------");
        System.out.println();
        System.out.println("Duplicates automatically removed by HashSet.");
        System.out.println();.ps1
    }
}