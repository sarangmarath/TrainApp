import java.util.*;

public class TrainApp {
    public static void main(String[] args) {
        int[] a = {72,56,24,70};

        for(int i=0;i<a.length-1;i++)
            for(int j=0;j<a.length-i-1;j++)
                if(a[j]>a[j+1]){
                    int t=a[j]; a[j]=a[j+1]; a[j+1]=t;
                }

        System.out.println(Arrays.toString(a));
    }
}