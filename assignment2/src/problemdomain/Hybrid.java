package problemdomain;

public class Hybrid extends Vehicle {
    public enum PowerTrain { E, A, PHEV }
    private PowerTrain powerTrain;
    private int electricRange;

    public Hybrid(long carId, String subtype, int speed, double fuel, int seats, int year,
                  String drivetrain, int price, int quantity, String powerCode, int electricRange) {
        super(carId, "Hybrid", subtype, speed, fuel, seats, year, drivetrain, price, quantity);
        this.powerTrain = PowerTrain.valueOf(powerCode.trim().toUpperCase());
        this.electricRange = electricRange;
    }

    private String powerLabel() {
        switch (powerTrain) {
            case E: return "Series Hybrid";
            case A: return "Parallel Hybrid";
            case PHEV: return "Plug-in Hybrid";
            default: return powerTrain.name();
        }
    }

    @Override
    public String toString() {
        return super.toString()
            + "Power Train:\t" + powerLabel() + "\n"
            + "Electric Range:\t" + electricRange + "\n";
    }

    @Override
    public String toDataString() {
        return String.join(";",
            String.valueOf(getCarId()),
            "Hybrid",
            getSubtype(),
            String.valueOf(getSpeed()),
            String.valueOf(getFuel()),
            String.valueOf(getSeats()),
            String.valueOf(getYear()),
            getDrivetrain(),
            String.valueOf(getPrice()),
            String.valueOf(getQuantity()),
            powerTrain.name(),
            String.valueOf(electricRange)
        );
    }
}
