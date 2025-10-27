package problemdomain;

public class PickupTruck extends Vehicle {
    public enum CargoBeds { SB, EB, DB }
    private CargoBeds cargoBeds;
    private int cargoCapacity;

    public PickupTruck(long carId, String subtype, int speed, double fuel, int seats, int year,
                       String drivetrain, int price, int quantity, String bedsCode, int cargoCapacity) {
        super(carId, "Pickup Truck", subtype, speed, fuel, seats, year, drivetrain, price, quantity);
        this.cargoBeds = CargoBeds.valueOf(bedsCode.trim().toUpperCase());
        this.cargoCapacity = cargoCapacity;
    }

    private String bedsLabel() {
        switch (cargoBeds) {
            case SB: return "Short Bed";
            case EB: return "Extended Bed";
            case DB: return "Dump Bed";
            default: return cargoBeds.name();
        }
    }

    @Override
    public String toString() {
        return super.toString()
            + "Cargo Capacity:\t" + cargoCapacity + "\n"
            + "Cargo Beds:\t" + bedsLabel() + "\n";
    }

    @Override
    public String toDataString() {
        return String.join(";",
            String.valueOf(getCarId()),
            "Pickup Truck",
            getSubtype(),
            String.valueOf(getSpeed()),
            String.valueOf(getFuel()),
            String.valueOf(getSeats()),
            String.valueOf(getYear()),
            getDrivetrain(),
            String.valueOf(getPrice()),
            String.valueOf(getQuantity()),
            cargoBeds.name(),
            String.valueOf(cargoCapacity)
        );
    }
}
