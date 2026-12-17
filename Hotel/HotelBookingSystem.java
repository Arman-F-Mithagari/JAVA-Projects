import java.util.Scanner;

public class HotelBookingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Define hotel dimensions: 3 floors, 5 rooms per floor

        boolean[][] rooms = new boolean[3][5];
        // false = available, true = booked

        boolean running = true;

        while (running) {
            System.out.println("\n--- Hotel Booking System ---");

            System.out.println("1. View Rooms");

            System.out.println("2. Book a Room");

            System.out.println("3. Exit");

            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    viewRooms(rooms);
                    break;

                case 2:
                    bookRoom(rooms, scanner);
                    break;

                case 3:
                    running = false;

                    System.out.println("Thank you for using the Hotel Booking System!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    // View room status
    public static void viewRooms(boolean[][] rooms) {
        System.out.println("\nRoom Status (F = Floor, R = Room):");
        for (int i = 0; i < rooms.length; i++) {

            System.out.print("Floor " + (i + 1) + ": ");

            for (int j = 0; j < rooms[i].length; j++) {

                String status = rooms[i][j] ? "[Booked]" : "[Available]";

                System.out.print("R" + (j + 1) + status + " ");
            }
            System.out.println();
        }
    }

    // Book a room
    public static void bookRoom(boolean[][] rooms, Scanner scanner) {
        System.out.print("Enter floor number (1-" + rooms.length +
                "): ");

        int floor = scanner.nextInt();

        System.out.print("Enter room number (1-" + rooms[0].length
                + "): ");

        int room = scanner.nextInt();

        // Validate input

        if (floor < 1 || floor > rooms.length || room < 1 || room > rooms[0].length) {
            System.out.println("Invalid floor or room number.");
            return;
        }

        if (rooms[floor - 1][room - 1]) {
            System.out.println("Sorry, that room is already booked.");
        } else {
            rooms[floor - 1][room - 1] = true;
            System.out.println("Room booked successfully!");
        }
    }
}
