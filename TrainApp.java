import java.util.*;

public class TrainApp {
    public static void main(String[] args) {
        String[] a = {"BG309","BG101","BG205"};
        Arrays.sort(a);

        int l=0,h=a.length-1;
        String key="BG205";
        boolean found=false;

        while(l<=h){
            int m=(l+h)/2;
            int c=a[m].compareTo(key);
            if(c==0){ found=true; break; }
            else if(c<0) l=m+1;
            else h=m-1;
        }

        System.out.println(found);
    }
}