import java.util.HashSet;
import java.util.Set;

public class TrainApp {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   === Train Consist Management App ===  ");
        System.out.println("=========================================");

        // UC3: Unique Bogie IDs using HashSet
        System.out.println("\n--- UC3: Unique Bogie IDs ---");
        Set<String> bogieIds = new HashSet<>();

        bogieIds.add("BOG-101");
        bogieIds.add("BOG-102");
        bogieIds.add("BOG-103");

        System.out.println("Current Bogie IDs: " + bogieIds);
        System.out.println("Adding duplicate ID (BOG-101)...");
        bogieIds.add("BOG-101"); 

        System.out.println("Final Bogie IDs: " + bogieIds);
        System.out.println("Total Unique Bogies: " + bogieIds.size());
    }
}