import java.util.*;
import java.util.regex.*;

public class UC11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String trainId = sc.nextLine();
        String cargo = sc.nextLine();

        Pattern p1 = Pattern.compile("TRN-\\d{4}");
        Pattern p2 = Pattern.compile("PET-[A-Z]{2}");

        System.out.println(p1.matcher(trainId).matches());
        System.out.println(p2.matcher(cargo).matches());
    }
}