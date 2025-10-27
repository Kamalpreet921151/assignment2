package problemdomain;

public abstract class Vehicle {
    private long carId;
    private String vehicleType;
    private String subtype;
    private int speed;
    private double fuel;
    private int seats;
    private int year;
    private String drivetrain;
    private int price;
    private int quantity;

    protected Vehicle(long carId, String vehicleType, String subtype, int speed, double fuel,
                      int seats, int year, String drivetrain, int price, int quantity) {
        this.carId = carId;
        this.vehicleType = vehicleType;
        this.subtype = subtype;
        this.speed = speed;
        this.fuel = fuel;
        this.seats = seats;
        this.year = year;
        this.drivetrain = drivetrain;
        this.price = price;
        this.quantity = quantity;
    }

    public long getCarId() { return carId; }
    public String getVehicleType() { return vehicleType; }
    public String getSubtype() { return subtype; }
    public int getSpeed() { return speed; }
    public double getFuel() { return fuel; }
    public int getSeats() { return seats; }
    public int getYear() { return year; }
    public String getDrivetrain() { return drivetrain; }
    public int getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public abstract String toDataString();

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Car ID:\t\t").append(carId).append('\n');
        sb.append("Vehicle Type:\t").append(vehicleType).append('\n');
        sb.append("Sub Type:\t").append(subtype).append('\n');
        sb.append("Speed:\t\t").append(speed).append('\n');
        sb.append("Fuel:\t\t").append(fuel).append('\n');
        sb.append("Number of Seats:\t").append(seats).append('\n');
        sb.append("Year:\t\t").append(year).append('\n');
        sb.append("DriveTrain:\t\t").append(drivetrain).append('\n');
        sb.append("Price:\t\t").append(price).append('\n');
        sb.append("Available:\t\t").append(quantity).append('\n');
        return sb.toString();
    }
}
