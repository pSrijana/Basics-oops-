package inheritanceexample;

public class Main {
    public static void main(String[] args) {
        System.out.println("----------VEHICLE PARENT CLASS---------");
        Vehicle v1 = new Vehicle();
        v1.start();
        v1.stop();
        v1.fuel();

        System.out.println("----------AIRVEHICLE CHILD CLASS---------");
        AirVehicle v2 = new AirVehicle();
        v2.start();
        v2.stop();
        v2.fuel();
        v2.travelAir();

        System.out.println("----------WATERVEHICLE CHILD CLASS---------");
        WaterVehicle v3 = new WaterVehicle();
        v3.start();
        v3.stop();
        v3.fuel();
        v3.travelWater();

        System.out.println("----------ROADVEHICLE CHILD CLASS---------");
        RoadVehicle v4 = new RoadVehicle();
        v4.start();
        v4.stop();
        v4.fuel();
        v4.travelRoad();

    }
}
