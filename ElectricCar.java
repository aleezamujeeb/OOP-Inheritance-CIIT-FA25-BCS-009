class ElectricCar extends Car {
    protected int batteryCapacity;
    protected int chargingTime;

    public ElectricCar(String brand, int speed, int numberOfDoors, String fuelType,
                       int batteryCapacity, int chargingTime) {
        super(brand, speed, numberOfDoors, fuelType);
        this.batteryCapacity = batteryCapacity;
        this.chargingTime = chargingTime;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Battery Capacity: " + batteryCapacity);
        System.out.println("Charging Time: " + chargingTime);
    }

    @Override
    public String toString() {
        return super.toString() + ", Battery: " + batteryCapacity + ", Charging Time: " + chargingTime;
    }
}