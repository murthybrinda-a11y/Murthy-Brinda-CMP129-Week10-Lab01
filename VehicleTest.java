public class VehicleTest
{
    public static void main(String[] args)
    {
        Car car1 = new Car("m3","bmw",2018);
        Car car2 = new Car("911","porsche",2007);


        Truck truck1 = new Truck("apocalypse","Ford",2025);
        Truck truck2 = new Truck("CyberTruck","Tesla",2026);


        car1.displayInfo();
        car1.displayType();
        System.out.println();


        car2.displayInfo();
        car2.displayType();
        System.out.println();


        truck1.displayInfo();
        truck1.displayType();
        System.out.println();


        truck2.displayInfo();
        truck2.displayType();
        System.out.println();


        System.out.println("Updated car information: " + car1.getModel());
        System.out.println();


        System.out.println("--- Updating car1 information ---");
        car1.setMake("BMW");
        car1.setModel("M3");
        car1.setYear(2024);


        car1.displayInfo();
        car1.displayType();
    }
}
