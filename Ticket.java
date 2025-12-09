import java.io.*;

public class Ticket {
    // Attributes
    private String passengerName;
    private String flightNumber;
    private String seatNumber;

    // Constructor
    public Ticket(String passengerName, String flightNumber, String seatNumber) {
        this.passengerName = passengerName;
        this.flightNumber = flightNumber;
        this.seatNumber = seatNumber;
    }

    // Method 1: Display ticket details
    public void printTicket() {
        System.out.println("----- TICKET DETAILS -----");
        System.out.println("Passenger: " + passengerName);
        System.out.println("Flight Number: " + flightNumber);
        System.out.println("Seat Number: " + seatNumber);
    }

    // Method 2: Change passenger name
    public void updatePassengerName(String newName) {
        this.passengerName = newName;
    }
public boolean isAvailable() {
    try {
        File file = new File("file.csv");
        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;

        // Skip header
        reader.readLine();

        // Look through rows
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");

            // If this is the row for our seat
            if (parts[0].equals(this.seatNumber)) {
                reader.close();
                return parts[1].equalsIgnoreCase("true");  
                // true = available, false = taken
            }
        }

        reader.close();

    } catch (Exception e) {
        e.printStackTrace();
    }

    // If seat doesn't exist in CSV → treat as NOT available
    return false;
}

    // CONFIRM TICKET & WRITE TO CSV
    public void confirmTicket() {
        if (!isAvailable()) {
            System.out.println("Seat " + seatNumber + " is already taken. Cannot confirm ticket.");
            return;
        }
        try {
            File file = new File("file.csv");

            // Append instead of overwrite
            PrintWriter writer = new PrintWriter(new FileWriter(file, true));

            // Build CSV row
            StringBuilder sb = new StringBuilder();
            sb.append(seatNumber).append(",");
            sb.append("false").append(",");
            sb.append(passengerName).append("\n");

            writer.write(sb.toString());
            writer.close();

            System.out.println("CSV updated successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Getters
    public String getPassengerName() {
        return passengerName;
    }

    public String getFlightNumber() {
        return flightNumber;
    }
}
