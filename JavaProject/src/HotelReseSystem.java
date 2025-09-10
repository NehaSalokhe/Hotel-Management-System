import java.util.Scanner;
public class HotelReseSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter number of stay: ");
        int stay = scanner.nextInt();

        System.out.println("\nSelect Room Type:");
        System.out.println("1. Standard Room - 100 per night");
        System.out.println("2. Connecting Room - 150 per night + 50 extra");
        System.out.print("Enter choice (1 or 2): ");
        int choice = scanner.nextInt();

        Room room = null; 

        if (choice == 1) {
            room = new StandardRoom(name, stay);
        } else if (choice == 2) {
            room = new Connectingroom(name,stay);
        } else {
            System.out.println("Invalid choice! Please choose only option 1 or 2.");
            return; 
        }

        
        room.displayDetails();
       
        Room.displayTotalBookings();
        
        room.thankYouMessage();

        scanner.close();
    }
}

	
