import java.util.LinkedHashSet;
import java.util.Set;

public class TrainApp {
    public static void main(String[] args) {
        System.out.println("\n--- UC5: Insertion Order ---");
        Set<String> linkedBogies = new LinkedHashSet<>();

        linkedBogies.add("Engine");
        linkedBogies.add("Sleeper");
        linkedBogies.add("AC Chair");
        linkedBogies.add("Cargo");

        System.out.println("Bogies in exact order of entry: " + linkedBogies);
    }
}