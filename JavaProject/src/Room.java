
abstract class Room {
    protected String customerName;
    protected int stay;
    protected final double baseRate; 
    
    private static int totalBookings = 0; 

  
    public Room(String customerName, int stay, double baseRate) {
        this.customerName = customerName;
        this.stay = stay;
        this.baseRate = baseRate;
        totalBookings++; 
    }

    
    public abstract double calculateCost();

     public void displayDetails() {
        System.out.println("\nReservation Details:");
        System.out.println("Customer Name: " + this.customerName);
        System.out.println("Staying Nights: " + this.stay);
        System.out.println("Total Cost: " + calculateCost());
    }

    
    public static void displayTotalBookings() {
        System.out.println("\nTotal Bookings: " + totalBookings);
    }

    
    public final void thankYouMessage() {
        System.out.println("Thank you for booking with us, " + customerName + "!");
    }
}