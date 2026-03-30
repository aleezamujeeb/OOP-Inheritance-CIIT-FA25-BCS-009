class Car extends Vehicle {
    protected int numberOfDoors;
    protected String fuelType;

    public Car(String brand, int speed, int numberOfDoors, String fuelType) {
        super(brand, speed);
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Number of Doors: " + numberOfDoors);
        System.out.println("Fuel Type: " + fuelType);
    }

    @Override
    public String toString() {
        return super.toString() + ", Doors: " + numberOfDoors + ", Fuel: " + fuelType;
    }
}