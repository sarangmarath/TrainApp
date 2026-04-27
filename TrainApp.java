public class TrainApp {

    static boolean search(String[] a, String key){
        if(a.length==0)
            throw new IllegalStateException("Empty data");

        for(String x:a)
            if(x.equals(key)) return true;

        return false;
    }

    public static void main(String[] args) {
        try{
            String[] a = {};
            search(a,"BG101");
        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}