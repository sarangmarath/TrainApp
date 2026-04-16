import java.util.TreeSet;
import java.util.SortedSet;

public class TrainApp {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   === Train Consist Management App ===  ");
        System.out.println("=========================================");

        System.out.println("\n--- UC4: Ordered Bogie IDs ---");
        SortedSet<String> sortedIds = new TreeSet<>();

        sortedIds.add("BOG-105");
        sortedIds.add("BOG-101");
        sortedIds.add("BOG-103");
        sortedIds.add("BOG-102");

        System.out.println("IDs sorted automatically: " + sortedIds);
        System.out.println("Smallest ID: " + sortedIds.first());
        System.out.println("Largest ID: " + sortedIds.last());
    }
}