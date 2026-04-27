class CargoException extends RuntimeException {
    CargoException(String m){ super(m); }
}

class Goods {
    String type;
    Goods(String t){ type=t; }

    void assign(String c){
        try{
            if(type.equals("Rectangular") && c.equals("Petroleum"))
                throw new CargoException("Unsafe");
            System.out.println("Assigned");
        } catch(Exception e){
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Done");
        }
    }
}

public class TrainApp {
    public static void main(String[] args) {
        new Goods("Rectangular").assign("Petroleum");
    }
}