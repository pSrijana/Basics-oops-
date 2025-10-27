package inheritanceexample;

public class RoadVehicle extends Vehicle {
    public void travelRoad(){
        System.out.println("Road travel");
    }
    @Override
    public void start() {
        System.out.println("Road vehicle has started");
    }
    @Override
    public void stop() {
        System.out.println("Road vehicle has stopped");
    }
    @Override
    public void fuel(){
        System.out.println("Road Fuel has fueled");
    }
}
