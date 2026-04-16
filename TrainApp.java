import java.util.*;

public class TrainApp {
    public static void main(String[] args) {
        List<String> consist = new ArrayList<>(Arrays.asList("Engine", "Sleeper", "Cargo", "AC Chair"));
        Iterator<String> it = consist.iterator();
        while (it.hasNext()) {
            String b = it.next();
            if (b.equals("Engine") || b.equals("Cargo")) it.remove();
        }
        System.out.println("Filtered list (Passenger only): " + consist);
    }
}