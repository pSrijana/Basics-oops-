package inheritanceexample;

public class AirVehicle extends Vehicle {
    public void travelAir(){
        System.out.println("Air travel");
        super.color = "White"; //variable from parent class
        System.out.println(super.color);
    }
    @Override
    public void start() {
        super.start(); //method from parent class
        System.out.println("Air vehicle has started");
    }
    @Override
    public void stop() {
        System.out.println("Air vehicle has stopped");
    }
    @Override
    public void fuel(){
        System.out.println("Air Fuel has fueled");
    }
}
