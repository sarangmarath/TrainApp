import java.util.*;

class Bogie {
    String type, cargo;
    Bogie(String t, String c){ type=t; cargo=c; }
}

public class UC12 {
    public static void main(String[] args) {
        List<Bogie> list = Arrays.asList(
            new Bogie("Cylindrical","Petroleum"),
            new Bogie("Rectangular","Coal")
        );

        boolean safe = list.stream()
            .allMatch(b -> !b.type.equals("Cylindrical") || b.cargo.equals("Petroleum"));

        System.out.println(safe);
    }
}