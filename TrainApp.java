import java.util.*;

public class TrainApp {
    public static void main(String[] args) {
        Map<String, List<String>> groups = new HashMap<>();
        groups.put("AC", Arrays.asList("BOG-1", "BOG-2"));
        groups.put("Sleeper", Arrays.asList("BOG-3", "BOG-4"));
        System.out.println("Grouped Bogies: " + groups);
    }
}
