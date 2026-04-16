import java.util.*;

public class TrainApp {
    public static void main(String[] args) {
        List<Integer> capacities = Arrays.asList(72, 54, 24, 72);
        int total = capacities.stream().reduce(0, Integer::sum);
        System.out.println("Total Train Seat Capacity: " + total);
    }
}