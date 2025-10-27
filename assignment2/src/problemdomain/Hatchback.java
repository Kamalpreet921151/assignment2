package problemdomain;

public class Hatchback extends Vehicle {
    public enum HatchType { S, T, P }
    private HatchType hatchType;

    public Hatchback(long carId, String subtype, int speed, double fuel, int seats, int year,
                     String drivetrain, int price, int quantity, String hatchCode) {
        super(carId, "Hatchback", subtype, speed, fuel, seats, year, drivetrain, price, quantity);
        this.hatchType = HatchType.valueOf(hatchCode.trim().toUpperCase());
    }

    private String hatchLabel() {
        switch (hatchType) {
            case S: return "Standard Liftgate";
            case T: return "Split Liftgate";
            case P: return "Power Liftgate";
            default: return hatchType.name();
        }
    }

    @Override
    public String toString() {
        return super.toString() + "Hatch Type:\t" + hatchLabel() + "\n";
    }

    @Override
    public String toDataString() {
        return String.join(";",
            String.valueOf(getCarId()),
            "Hatchback",
            getSubtype(),
            String.valueOf(getSpeed()),
            String.valueOf(getFuel()),
            String.valueOf(getSeats()),
            String.valueOf(getYear()),
            getDrivetrain(),
            String.valueOf(getPrice()),
            String.valueOf(getQuantity()),
            hatchType.name()
        );
    }
}
