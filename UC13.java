import java.util.*;
import java.util.stream.*;

public class UC13 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<100000;i++) list.add(i);

        long s1 = System.nanoTime();
        List<Integer> l1 = new ArrayList<>();
        for(int x:list) if(x>50000) l1.add(x);
        long e1 = System.nanoTime();

        long s2 = System.nanoTime();
        List<Integer> l2 = list.stream().filter(x->x>50000).collect(Collectors.toList());
        long e2 = System.nanoTime();

        System.out.println(e1-s1);
        System.out.println(e2-s2);
    }
}