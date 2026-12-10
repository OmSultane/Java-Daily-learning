
 class Vehicle {
    void start(){
        System.out.println("Car started");
    }
    void stop(){
        System.out.println("Car stopped");
    }
}

class Car extends Vehicle{
    void car(){
        System.out.println("Car Running");
    }
}

public class Maain{
    public static void main(String[] args) {
        
        Vehicle c = new Vehicle();

        c.start();
        c.stop();
        // c.car();
    }
}


