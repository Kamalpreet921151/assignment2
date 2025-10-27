package app;

import problemdomain.Vehicle;
import problemdomain.Sedan;
import problemdomain.Hatchback;
import problemdomain.SUV;
import problemdomain.Hybrid;
import problemdomain.PickupTruck;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class DriveMastersApp {

    private static final String DATA_PATH = "res/vehicles.txt";
    private static final Random RNG = new Random();

    public static void main(String[] args) {
        List<Vehicle> inventory = loadVehicles(DATA_PATH);
        if (inventory.isEmpty()) {
            System.out.println("No vehicles loaded. Check file path and format: " +
                    Paths.get(DATA_PATH).toAbsolutePath());
            return;
        }
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("\nEnter option: ");
            String choice = sc.nextLine().trim();
            System.out.println();
            if ("1".equals(choice)) {
                purchaseVehicle(sc, inventory);
            } else if ("2".equals(choice)) {
                displayByType(sc, inventory);
            } else if ("3".equals(choice)) {
                displayBySubtype(sc, inventory);
            } else if ("4".equals(choice)) {
                displayRandom(sc, inventory);
            } else if ("5".equals(choice)) {
                saveVehicles(DATA_PATH, inventory);
                System.out.println("\nGoodbye!");
                running = false;
            } else {
                System.out.println("Invalid option. Please choose 1-5.\n");
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("Welcome to DriveMasters\n");
        System.out.println("Please choose any option below");
        System.out.println("---------------------------------");
        System.out.println("1\tPurchase Vehicle");
        System.out.println("2\tDisplay Vehicles by Type");
        System.out.println("3\tDisplay Vehicles by Subtype");
        System.out.println("4\tProduce a Random List of Vehicles");
        System.out.println("5\tSave & Exit\n");
    }

    private static void purchaseVehicle(Scanner sc, List<Vehicle> inventory) {
        System.out.print("Enter CarId: ");
        String input = sc.nextLine().trim();
        long id;
        try {
            id = Long.parseLong(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid CarID.\n");
            return;
        }
        Vehicle match = null;
        for (Vehicle v : inventory) {
            if (v.getCarId() == id) {
                match = v;
                break;
            }
        }
        if (match == null) {
            System.out.println("CarID not found.\n");
            return;
        }
        if (match.getQuantity() > 0) {
            match.setQuantity(match.getQuantity() - 1);
            System.out.println("\nThe Vehicle \"" + match.getVehicleType() + " " + match.getSubtype()
                    + "\" has been checked out.\n\n");
        } else {
            System.out.println("Vehicle is not available.\n");
        }
    }

    private static void displayByType(Scanner sc, List<Vehicle> inventory) {
        System.out.print("Enter vehicle type to search for: (Sedan, SUV, Hatchback, Pickup Truck and Hybrid car) ");
        String type = sc.nextLine().trim();
        List<Vehicle> matches = new ArrayList<Vehicle>();
        for (Vehicle v : inventory) {
            if (v.getVehicleType().equalsIgnoreCase(type)) {
                matches.add(v);
            }
        }
        if (matches.isEmpty()) {
            System.out.println("No matching vehicles.\n");
            return;
        }
        System.out.println("Matching vehicles:\n");
        for (Vehicle v : matches) {
            System.out.println(v);
            System.out.println();
        }
    }

    private static void displayBySubtype(Scanner sc, List<Vehicle> inventory) {
        System.out.println("#\tSub Type");
        System.out.println("1\tSedan");
        System.out.println("2\tHatchBack");
        System.out.println("3\tSUV");
        System.out.println("4\tHybrid");
        System.out.println("5\tPickup Truck\n");
        System.out.print("Enter type of vehicle: ");
        String opt = sc.nextLine().trim();
        System.out.println();
        if ("1".equals(opt)) {
            System.out.print("Enter a format (L for Large/Spacious trunk, S for Small Trunk, or M for Moderate Trunk): ");
            String trunk = sc.nextLine().trim().toUpperCase();
            List<Vehicle> out = new ArrayList<Vehicle>();
            for (Vehicle v : inventory) {
                if (v instanceof Sedan) {
                    if (((Sedan) v).toDataString().endsWith(";" + trunk)) out.add(v);
                }
            }
            printMatches(out);
        } else if ("2".equals(opt)) {
            System.out.print("Enter HatchType (S for Standard Liftgate, T for Split Liftgate, P for Power Liftgate): ");
            String hatch = sc.nextLine().trim().toUpperCase();
            List<Vehicle> out = new ArrayList<Vehicle>();
            for (Vehicle v : inventory) {
                if (v instanceof Hatchback) {
                    if (((Hatchback) v).toDataString().endsWith(";" + hatch)) out.add(v);
                }
            }
            printMatches(out);
        } else if ("3".equals(opt)) {
            System.out.print("Enter Drivetrain (AWD for All Wheel Drive, 4WD for Four Wheel Drive): ");
            String drive = sc.nextLine().trim().toUpperCase();
            List<Vehicle> out = new ArrayList<Vehicle>();
            for (Vehicle v : inventory) {
                if (v instanceof SUV) {
                    if (v.getDrivetrain().equalsIgnoreCase(drive)) out.add(v);
                }
            }
            printMatches(out);
        } else if ("4".equals(opt)) {
            System.out.print("Enter a PowerTrain (E for Series Hybrid , A for Parallel Hybrid, PHEV for Plug-in Hybrid): ");
            String ptrain = sc.nextLine().trim().toUpperCase();
            List<Vehicle> out = new ArrayList<Vehicle>();
            for (Vehicle v : inventory) {
                if (v instanceof Hybrid) {
                    String[] parts = ((Hybrid) v).toDataString().split(";");
                    if (parts.length > 10 && parts[10].equalsIgnoreCase(ptrain)) out.add(v);
                }
            }
            printMatches(out);
        } else if ("5".equals(opt)) {
            System.out.print("Enter CargoBeds (SB for Short Beds , EB for Extended Beds, DB for Dump Beds): ");
            String beds = sc.nextLine().trim().toUpperCase();
            List<Vehicle> out = new ArrayList<Vehicle>();
            for (Vehicle v : inventory) {
                if (v instanceof PickupTruck) {
                    String[] parts = ((PickupTruck) v).toDataString().split(";");
                    if (parts.length > 10 && parts[10].equalsIgnoreCase(beds)) out.add(v);
                }
            }
            printMatches(out);
        } else {
            System.out.println("Invalid selection.\n");
        }
    }

    private static void printMatches(List<Vehicle> list) {
        if (list.isEmpty()) {
            System.out.println("No matching vehicles.\n");
            return;
        }
        System.out.println("\nMatching Vehicles:\n");
        for (Vehicle v : list) {
            System.out.println(v);
            System.out.println();
        }
    }

    private static void displayRandom(Scanner sc, List<Vehicle> inventory) {
        System.out.print("Enter number of vehicles to display: ");
        String nStr = sc.nextLine().trim();
        int n;
        try {
            n = Integer.parseInt(nStr);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.\n");
            return;
        }
        if (n < 0) n = 0;
        if (n > inventory.size()) n = inventory.size();
        List<Vehicle> copy = new ArrayList<Vehicle>(inventory);
        Collections.shuffle(copy, RNG);
        System.out.println("\nRandom Vehicles:\n");
        boolean first = true;
        for (int i = 0; i < n; i++) {
            if (!first) System.out.println("----------------------------------\n");
            System.out.println(copy.get(i));
            first = false;
        }
        System.out.println();
    }

    private static List<Vehicle> loadVehicles(String path) {
        List<Vehicle> list = new ArrayList<Vehicle>();
        try {
            List<String> lines = Files.readAllLines(Paths.get(path));
            for (String raw : lines) {
                String line = raw.trim();
                if (line.isEmpty()) continue;
                String[] t = line.split(";");
                long carId = Long.parseLong(t[0].trim());
                char firstDigit = t[0].charAt(0);
                String subtype = t[2].trim();
                int speed = Integer.parseInt(t[3].trim());
                double fuel = Double.parseDouble(t[4].trim());
                int seats = Integer.parseInt(t[5].trim());
                int year = Integer.parseInt(t[6].trim());
                String drivetrain = t[7].trim();
                int price = Integer.parseInt(t[8].trim());
                int quantity = Integer.parseInt(t[9].trim());
                switch (firstDigit) {
                    case '1': {
                        String trunk = t[10].trim();
                        list.add(new Sedan(carId, subtype, speed, fuel, seats, year, drivetrain, price, quantity, trunk));
                        break;
                    }
                    case '2': {
                        String hatch = t[10].trim();
                        list.add(new Hatchback(carId, subtype, speed, fuel, seats, year, drivetrain, price, quantity, hatch));
                        break;
                    }
                    case '3': {
                        list.add(new SUV(carId, subtype, speed, fuel, seats, year, drivetrain, price, quantity));
                        break;
                    }
                    case '4':
                    case '5': {
                        String power = t[10].trim();
                        int erange = Integer.parseInt(t[11].trim());
                        list.add(new Hybrid(carId, subtype, speed, fuel, seats, year, drivetrain, price, quantity, power, erange));
                        break;
                    }
                    case '6': {
                        String beds = t[10].trim();
                        int capacity = Integer.parseInt(t[11].trim());
                        list.add(new PickupTruck(carId, subtype, speed, fuel, seats, year, drivetrain, price, quantity, beds, capacity));
                        break;
                    }
                    default:
                        System.err.println("Unknown vehicle type for line: " + line);
                }
            }
        } catch (IOException ex) {
            System.err.println("Failed to read file: " + ex.getMessage());
        }
        return list;
    }

    private static void saveVehicles(String path, List<Vehicle> inventory) {
        System.out.print("Saving Vehicles... ");
        try {
            PrintWriter pw = new PrintWriter(Files.newBufferedWriter(Paths.get(path)));
            try {
                for (Vehicle v : inventory) pw.println(v.toDataString());
            } finally {
                pw.close();
            }
            System.out.println("Done!\n");
        } catch (IOException ex) {
            System.out.println("ERROR: " + ex.getMessage() + "\n");
        }
    }
}
