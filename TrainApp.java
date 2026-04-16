import java.util.HashMap;
import java.util.Map;

public class TrainApp {
    public static void main(String[] args) {
        System.out.println("\n--- UC6: Bogie Capacity Map ---");
        Map<String, Integer> capacities = new HashMap<>();

        capacities.put("Sleeper", 72);
        capacities.put("AC Chair", 54);
        capacities.put("Cargo", 120);

        for (Map.Entry<String, Integer> entry : capacities.entrySet()) {
            System.out.println(entry.getKey() + " Capacity: " + entry.getValue());
        }
    }
}