
import java.util.Scanner;

public class ViewTicketBooking {

    private static ViewSeat[] seats = new ViewSeat[30];
    private static int nextReferenceNumber = 1;
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        initializeSeats();

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("     UBEC MOUNTAIN VIEW PARK");
            System.out.println("       TICKET BOOKING");
            System.out.println("================================");
            System.out.println("1. View Available Seats");
            System.out.println("2. Book a Seat");
            System.out.println("3. View My Booking");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                choice = 0;
            }

            switch (choice) {
                case 1:
                  displaySeats();
                  System.out.print("\nPress Enter to return to the main menu...");
                  input.nextLine();
                  break;

                case 2:
                    bookSeat();
                    break;

                case 3:
                    viewBooking();
                    break;

                case 4:
                    cancelBooking();
                    break;

                case 5:
                    System.out.println("Thank you for visiting Ubec Mountain View Park!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 5);
    }

    private static void initializeSeats() {

        int index = 0;

        for (int i = 1; i <= 10; i++) {
            seats[index++] = new FrontViewSeat("F" + i);
        }

        for (int i = 1; i <= 10; i++) {
            seats[index++] = new MiddleViewSeat("M" + i);
        }

        for (int i = 1; i <= 10; i++) {
            seats[index++] = new BackViewSeat("B" + i);
        }
    }

    private static void displaySeats() {

    System.out.println("\n============================== SEAT LIST ==============================");
    System.out.printf("%-43s %-43s %s%n", "FRONT VIEW", "MIDDLE VIEW", "BACK VIEW");
    System.out.println("------------------------------------------------------------------------");

    for (int i = 0; i < 10; i++) {

        ViewSeat front = seats[i];
        ViewSeat middle = seats[i + 10];
        ViewSeat back = seats[i + 20];

        System.out.printf("%-43s %-43s %s%n",
            formatSeat(front),
            formatSeat(middle),
            formatSeat(back)
        );
    }
}


      private static String formatSeat(ViewSeat seat) {

    String status = seat.isBooked() ? "Booked" : "Available";

    return seat.getSeatNumber() + " | "
        + seat.getViewType() + " | PHP "
        + String.format("%.1f", seat.getPrice())
        + " | " + status;
    }

    private static void bookSeat() {

        System.out.println("\n========== BOOK A SEAT ==========");

        String name;

        while (true) {
        System.out.print("Enter your name: ");
        name = input.nextLine().trim();

        if (name.isEmpty()) {
        System.out.println("Name cannot be empty. Please try again.");
        } 
        else if (!name.matches("[a-zA-Z ]+")) {
        System.out.println("Invalid name. Please enter letters only.");
        } 
        else {
        break;
    }
}

        displaySeats();

        ViewSeat selectedSeat = null;

        while (selectedSeat == null) {

    System.out.print("\nEnter your preferred seat number (or type MENU to return): ");
    String seatNumber = input.nextLine().trim();

    if (seatNumber.equalsIgnoreCase("MENU")) {
        System.out.println("Returning to main menu...");
        return;
    }

    if (seatNumber.isEmpty()) {
        System.out.println("Seat number cannot be empty. Please try again.");
        continue;
    }

    selectedSeat = findSeat(seatNumber);

    if (selectedSeat == null) {
        System.out.println("Seat does not exist. Please enter a correct seat number.");
    }
}

        System.out.println("\n========== BOOKING CONFIRMATION ==========");
        System.out.println("Customer Name: " + name);
        System.out.println("Seat Number: " + selectedSeat.getSeatNumber());
        System.out.println("View Type: " + selectedSeat.getViewType());
        System.out.printf("Total Price: PHP %.2f%n", calculateTotal(selectedSeat));
        System.out.println("==========================================");

        System.out.print("Confirm booking? (Yes/No): ");
        String confirmation = input.nextLine().trim();

        if (confirmation.equalsIgnoreCase("No")) {
        System.out.println("Booking cancelled. No seat was reserved.");

        System.out.print("\nPress Enter to return to the main menu...");
        input.nextLine();
        return;
         }

        if (!confirmation.equalsIgnoreCase("Yes")) {
         System.out.println("Invalid input. Please enter Yes or No.");

         System.out.print("\nPress Enter to return to the main menu...");
         input.nextLine();
         return;
         }

         String reference = String.format(
         "UBEC-%03d", nextReferenceNumber
         );

         Bookable booking = selectedSeat;

         if (booking.book(name, reference)) {

            nextReferenceNumber++;

            System.out.println("\n========== BOOKING RECEIPT ==========");
            System.out.println("Booking Successful!");
            System.out.println("Customer Name: " + name);
            System.out.println("Booking Reference: " + reference);
            System.out.println("Seat Number: " + selectedSeat.getSeatNumber());
            System.out.println("View Type: " + selectedSeat.getViewType());
            System.out.printf("Total Price: PHP %.2f%n", calculateTotal(selectedSeat));
            System.out.println("Booking Status: Confirmed");
            System.out.println("=====================================");
            
            System.out.print("\nPress Enter to return to the main menu...");
            input.nextLine();

        } else {
            System.out.println("Sorry, this seat is already booked.");
        }
    }

    private static void viewBooking() {

        System.out.println("\n========== VIEW MY BOOKING ==========");

        System.out.print("Enter your name: ");
        String name = input.nextLine().trim();

         if (name.isEmpty()) {
         System.out.println("Name cannot be empty.");
         return;
         }

         System.out.print("Enter booking reference: ");
         String reference = input.nextLine().trim();

         if (reference.isEmpty()) {
         System.out.println("Booking reference cannot be empty.");
         return;
         }

        ViewSeat seat = findBooking(name, reference);

        if (seat == null) {
        System.out.println("No matching booking found.");

        System.out.print("\nPress Enter to return to the main menu...");
        input.nextLine();

        return;
        }

        System.out.println("\n========== BOOKING DETAILS ==========");
         System.out.println("Customer Name: " + seat.getCustomerName());
         System.out.println("Booking Reference: " + seat.getBookingReference());
         System.out.println("Seat Number: " + seat.getSeatNumber());
         System.out.println("View Type: " + seat.getViewType());
         System.out.printf("Total Price: PHP %.2f%n", calculateTotal(seat));
         System.out.println("Booking Status: Confirmed");
         System.out.println("=====================================");
         
         System.out.print("\nPress Enter to return to the main menu...");
         input.nextLine();
         }

    private static void cancelBooking() {

        System.out.println("\n========== CANCEL BOOKING ==========");

        System.out.print("Enter your name: ");
         String name = input.nextLine().trim();

      if (name.isEmpty()) {
    System.out.println("Name cannot be empty.");
    return;
    }

      if (!name.matches("[a-zA-Z ]+")) {
    System.out.println("Invalid name. Please enter letters only.");
    return;
    }

      System.out.print("Enter booking reference: ");
      String reference = input.nextLine().trim();

      if (reference.isEmpty()) {
       System.out.println("Booking reference cannot be empty.");
       return;
       }
   
        ViewSeat seat = findBooking(name, reference);

         if (seat == null) {
          System.out.println("No matching booking found.");
            return;
         }

         Bookable booking = seat;

        if (booking.cancel(name, reference)) {
        System.out.println("Booking cancelled successfully.");
        } else {
        System.out.println("Unable to cancel booking.");
        }

        System.out.print("\nPress Enter to return to the main menu...");
        input.nextLine();
        }
      private static double calculateTotal(ViewSeat seat) {
      return seat.getPrice();
        }
      private static ViewSeat findSeat(String seatNumber) {

        for (ViewSeat seat : seats) {
            if (seat.getSeatNumber().equalsIgnoreCase(seatNumber)) {
                return seat;
            }
        }

        return null;
    }

    private static ViewSeat findBooking(String name, String reference) {

        for (ViewSeat seat : seats) {

            if (seat.isBooked()
                    && seat.getCustomerName().equalsIgnoreCase(name)
                    && seat.getBookingReference().equals(reference)) {
                return seat;
            }
        }

        return null;
    }
}
