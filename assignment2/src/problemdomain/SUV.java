package problemdomain;

public class SUV extends Vehicle {
    public SUV(long carId, String subtype, int speed, double fuel, int seats, int year,
               String drivetrain, int price, int quantity) {
        super(carId, "SUV", subtype, speed, fuel, seats, year, drivetrain, price, quantity);
    }

    @Override
    public String toString() {
        return super.toString() + "DriveTrain:\t" + getDrivetrain() + "\n";
    }

    @Override
    public String toDataString() {
        return String.join(";",
            String.valueOf(getCarId()),
            "SUV",
            getSubtype(),
            String.valueOf(getSpeed()),
            String.valueOf(getFuel()),
            String.valueOf(getSeats()),
            String.valueOf(getYear()),
            getDrivetrain(),
            String.valueOf(getPrice()),
            String.valueOf(getQuantity())
        );
    }
}
