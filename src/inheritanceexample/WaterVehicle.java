package inheritanceexample;

public class WaterVehicle extends Vehicle {
    public void travelWater(){
        System.out.println("Water travel");
    }
    @Override
    public void start() {
        System.out.println("Water vehicle has started");
    }
    @Override
    public void stop() {
        System.out.println("Water vehicle has stopped");
    }
    @Override
    public void fuel(){
        System.out.println("Water Fuel has fueled");
    }
}
