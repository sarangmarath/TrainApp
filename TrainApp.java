class InvalidCapacityException extends Exception {
    InvalidCapacityException(String msg){ super(msg); }
}

class Passenger {
    int cap;
    Passenger(int c) throws InvalidCapacityException {
        if(c<=0) throw new InvalidCapacityException("Invalid");
        cap=c;
    }
}

public class TrainApp {
    public static void main(String[] args) {
        try {
            new Passenger(-1);
        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}