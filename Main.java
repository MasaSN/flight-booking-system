
public class Main {
    public static void main(String[] args) {
        
        // Create a ticket object
        Ticket t = new Ticket("Masa", "TK123", "12A");

        // Test method 1: print ticket
        t.printTicket();

        // Test method 2: write to CSV
        t.confirmTicket();

        System.out.println("Test completed!");
    }
}
