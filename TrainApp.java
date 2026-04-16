import java.util.*;

class Bogie {
    String type;
    int capacity;
    Bogie(String t, int c) { this.type = t; this.capacity = c; }
    @Override public String toString() { return type + "(" + capacity + ")"; }
}

public class TrainApp {
    public static void main(String[] args) {
        List<Bogie> list = new ArrayList<>();
        list.add(new Bogie("Sleeper", 72));
        list.add(new Bogie("AC Chair", 54));
        list.add(new Bogie("General", 90));

        Collections.sort(list, (b1, b2) -> Integer.compare(b1.capacity, b2.capacity));
        System.out.println("Bogies sorted by capacity: " + list);
    }
}