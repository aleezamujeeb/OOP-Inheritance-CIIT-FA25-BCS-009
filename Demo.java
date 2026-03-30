public class Demo {
    public static void main(String[] args) {

        Vehicle v = new Vehicle("Toyota", 120);
        System.out.println("=== Vehicle ===");
        v.display();
        System.out.println(v.toString());
        v.start();
        v.stop();

        System.out.println();

        Car c = new Car("Honda", 140, 4, "Petrol");
        System.out.println("=== Car ===");
        c.display();
        System.out.println(c.toString());
        c.start();
        c.stop();

        System.out.println();

        ElectricCar e = new ElectricCar("Tesla", 200, 4, "Electric", 75, 8);
        System.out.println("=== ElectricCar ===");
        e.display();
        System.out.println(e.toString());
        e.start();
        e.stop();
    }
}