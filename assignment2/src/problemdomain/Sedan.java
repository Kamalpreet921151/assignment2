package problemdomain;

public class Sedan extends Vehicle {
    public enum TrunkSize { L, S, M }
    private TrunkSize trunkSize;

    public Sedan(long carId, String subtype, int speed, double fuel, int seats, int year,
                 String drivetrain, int price, int quantity, String trunkCode) {
        super(carId, "Sedan", subtype, speed, fuel, seats, year, drivetrain, price, quantity);
        this.trunkSize = TrunkSize.valueOf(trunkCode.trim().toUpperCase());
    }

    private String trunkLabel() {
        switch (trunkSize) {
            case L: return "Large/spacious Trunk";
            case S: return "Small Trunk";
            case M: return "Moderate Trunk";
            default: return trunkSize.name();
        }
    }

    @Override
    public String toString() {
        return super.toString() + "Trunk Size:\t" + trunkLabel() + "\n";
    }

    @Override
    public String toDataString() {
        return String.join(";",
            String.valueOf(getCarId()),
            "Sedan",
            getSubtype(),
            String.valueOf(getSpeed()),
            String.valueOf(getFuel()),
            String.valueOf(getSeats()),
            String.valueOf(getYear()),
            getDrivetrain(),
            String.valueOf(getPrice()),
            String.valueOf(getQuantity()),
            trunkSize.name()
        );
    }
}
