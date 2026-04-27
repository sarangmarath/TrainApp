public class TrainApp {
    public static void main(String[] args) {
        String[] a = {"BG101","BG205","BG309"};
        String key="BG309";

        boolean found=false;
        for(String x:a)
            if(x.equals(key)) found=true;

        System.out.println(found);
    }
}