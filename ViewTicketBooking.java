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
            System.out.println("2. Book Seats");
            System.out.println("3. View My Booking");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                choice = 0;
            }

            switch (choice) {
                case 1:
                    displaySeats();
                    pause();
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
        System.out.printf("%-43s %-43s %s%n",
                "                FRONT VIEW",
                "               MIDDLE VIEW",
                "               BACK VIEW");
        System.out.println("------------------------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < 10; i++) {

            ViewSeat front = seats[i];
            ViewSeat middle = seats[i + 10];
            ViewSeat back = seats[i + 20];

            System.out.printf("%-43s %-43s %s%n",
                    formatSeat(front),
                    formatSeat(middle),
                    formatSeat(back));
        }
    }

    private static String formatSeat(ViewSeat seat) {

        String status = seat.isBooked() ? "Booked" : "Available";

        return seat.getSeatNumber() + " | "
                + seat.getViewType() + " | PHP "
                + String.format("%.2f", seat.getPrice())
                + " | " + status;
    }

    private static void bookSeat() {

        System.out.println("\n========== BOOK SEATS ==========");

        String name;

        while (true) {
         System.out.print("Enter your name (or type BACK to return): ");
         name = input.nextLine().trim();

        if (name.equalsIgnoreCase("BACK")) {
        System.out.println("Returning to main menu...");
        return;
         }

         if (name.isEmpty()) {
             System.out.println("Name cannot be empty. Please enter your name.");
         } else if (!name.matches("[a-zA-Z ]+")) {
         System.out.println("Invalid name. Please enter letters only.");
         } else {
        break;
    }
}

        displaySeats();

        ViewSeat[] selectedSeats = new ViewSeat[30];
        int count = 0;

        while (true) {

            System.out.print("\nEnter seat number (DONE to finish, MENU to return): ");
            String seatNumber = input.nextLine().trim();

            if (seatNumber.equalsIgnoreCase("MENU")) {
                System.out.println("Returning to main menu...");
                return;
            }

            if (seatNumber.equalsIgnoreCase("DONE")) {
                if (count == 0) {
                    System.out.println("Please select at least one seat.");
                    continue;
                }
                break;
            }

            if (seatNumber.isEmpty()) {
                System.out.println("Seat number cannot be empty.");
                continue;
            }

            ViewSeat selectedSeat = findSeat(seatNumber);

            if (selectedSeat == null) {
                System.out.println("Seat does not exist. Please try again.");
                continue;
            }

            if (selectedSeat.isBooked()) {
                System.out.println("Sorry, this seat is already booked.");
                continue;
            }

            boolean duplicate = false;

            for (int i = 0; i < count; i++) {
                if (selectedSeats[i].getSeatNumber().equalsIgnoreCase(seatNumber)) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                System.out.println("You already selected this seat.");
                continue;
            }

            selectedSeats[count] = selectedSeat;
            count++;

            System.out.println(seatNumber + " added successfully!");
        }

        System.out.println("\n========== BOOKING CONFIRMATION ==========");
        System.out.println("Customer Name: " + name);

        for (int i = 0; i < count; i++) {
            System.out.printf("%s - %s - PHP %.2f%n",
                    selectedSeats[i].getSeatNumber(),
                    selectedSeats[i].getViewType(),
                    selectedSeats[i].getPrice());
        }

        System.out.println("Total Seats: " + count);
        System.out.printf("Total Price: PHP %.2f%n", calculateTotal(selectedSeats, count));
        System.out.println("==========================================");

        String confirmation;

        while (true) {
            System.out.print("Confirm booking? (Yes/No): ");
            confirmation = input.nextLine().trim();

            if (confirmation.equalsIgnoreCase("Yes")
                    || confirmation.equalsIgnoreCase("No")) {
                break;
            }

            System.out.println("Invalid input. Please enter Yes or No.");
        }

        if (confirmation.equalsIgnoreCase("No")) {
            System.out.println("Booking cancelled. No seats were reserved.");
            pause();
            return;
        }

        String reference = String.format("UBEC-%03d", nextReferenceNumber);
        int bookedCount = 0;

         for (int i = 0; i < count; i++) {

            Bookable booking = selectedSeats[i];

            if (booking.book(name, reference)) {
            bookedCount++;
         } else {
           break;
         }
      }

        if (bookedCount != count) {

            for (int i = 0; i < bookedCount; i++) {
                selectedSeats[i].cancel(name, reference);
            }

            System.out.println("Booking failed. Please try again.");

        } else {

            nextReferenceNumber++;

            System.out.println("\n========== BOOKING RECEIPT ==========");
            System.out.println("Booking Successful!");
            System.out.println("Customer Name: " + name);
            System.out.println("Booking Reference: " + reference);

            for (int i = 0; i < count; i++) {
                System.out.printf("%s - %s - PHP %.2f%n",
                        selectedSeats[i].getSeatNumber(),
                        selectedSeats[i].getViewType(),
                        selectedSeats[i].getPrice());
            }

            System.out.println("Total Seats: " + count);
            System.out.printf("Total Price: PHP %.2f%n", calculateTotal(selectedSeats, count));
            System.out.println("Booking Status: Confirmed");
            System.out.println("=====================================");
        }

        pause();
    }

    private static void viewBooking() {

        System.out.println("\n========== VIEW MY BOOKING ==========");

        System.out.print("Enter your name: ");
        String name = input.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            pause();
            return;
        }

        System.out.print("Enter booking reference: ");
        String reference = input.nextLine().trim();

        if (reference.isEmpty()) {
            System.out.println("Booking reference cannot be empty.");
            pause();
            return;
        }

        int count = 0;
        double total = 0;

        for (ViewSeat seat : seats) {
            if (seat.isBooked()
                    && seat.getCustomerName().equalsIgnoreCase(name)
                    && seat.getBookingReference().equalsIgnoreCase(reference)) {

                if (count == 0) {
                    System.out.println("\n========== BOOKING DETAILS ==========");
                    System.out.println("Customer Name: " + seat.getCustomerName());
                    System.out.println("Booking Reference: " + seat.getBookingReference());
                }

                System.out.printf("%s - %s - PHP %.2f%n",
                        seat.getSeatNumber(),
                        seat.getViewType(),
                        seat.getPrice());

                total += seat.getPrice();
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No matching booking found.");
        } else {
            System.out.println("Total Seats: " + count);
            System.out.printf("Total Price: PHP %.2f%n", total);
            System.out.println("Booking Status: Confirmed");
            System.out.println("=====================================");
        }

        pause();
    }

    private static void cancelBooking() {

        System.out.println("\n========== CANCEL BOOKING ==========");

        System.out.print("Enter your name: ");
        String name = input.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            pause();
            return;
        }

        if (!name.matches("[a-zA-Z ]+")) {
            System.out.println("Invalid name. Please enter letters only.");
            pause();
            return;
        }

        System.out.print("Enter booking reference: ");
        String reference = input.nextLine().trim();

        if (reference.isEmpty()) {
            System.out.println("Booking reference cannot be empty.");
            pause();
            return;
        }

        int cancelledCount = 0;

        for (ViewSeat seat : seats) {
            if (seat.isBooked()
                    && seat.getCustomerName().equalsIgnoreCase(name)
                    && seat.getBookingReference().equalsIgnoreCase(reference)) {

                if (seat.cancel(name, reference)) {
                    cancelledCount++;
                }
            }
        }

        if (cancelledCount == 0) {
            System.out.println("No matching booking found. Nothing was cancelled.");
        } else {
            System.out.println("Booking cancelled successfully.");
            System.out.println("Number of seats cancelled: " + cancelledCount);
        }

        pause();
    }

    private static double calculateTotal(ViewSeat[] selectedSeats, int count) {

        double total = 0;

        for (int i = 0; i < count; i++) {
            total += selectedSeats[i].getPrice();
        }

        return total;
    }

    private static ViewSeat findSeat(String seatNumber) {

        for (ViewSeat seat : seats) {
            if (seat.getSeatNumber().equalsIgnoreCase(seatNumber)) {
                return seat;
            }
        }

        return null;
    }

    private static void pause() {
        System.out.print("\nPress Enter to return to the main menu...");
        input.nextLine();
    }
}
