import java.util.ArrayList;
import java.util.List;

public class TrainConsistApp {

    public static void main(String[] args) {

        // ── Welcome Banner ───────────────────────────────────────────────
        System.out.println("============================================");
        System.out.println("    === Train Consist Management App ===    ");
        System.out.println("============================================");
        System.out.println();

        // ── UC1: Initialize an em
        // pty List using ArrayList ─────────────────
        // List<String> is used here as a placeholder for bogie objects.
        // In later UCs this will be replaced with a proper Bogie type.
        List<String> bogies = new ArrayList<>();

        // ── Display Initial Consist Summary ──────────────────────────────
        System.out.println("--------------------------------------------");
        System.out.println("         Initial Consist Summary            ");
        System.out.println("--------------------------------------------");
        System.out.println("Train Status   : Initialized");
        System.out.println("Total Bogies   : " + bogies.size());
        System.out.println("--------------------------------------------");
        System.out.println();
        System.out.println("Application started successfully.");
        System.out.println("Ready to manage train consist.");
        System.out.println();
    }
}