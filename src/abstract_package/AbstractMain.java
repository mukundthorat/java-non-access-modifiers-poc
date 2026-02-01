package abstract_package;

public class AbstractMain {
    public static void main(String[] args) {
        //Vehicle v =new Vehicle();   //cannot instantiate abstract method

        Vehicle vehicle=new Bike();
        vehicle.fuelType();
        vehicle.start();

    }
}
