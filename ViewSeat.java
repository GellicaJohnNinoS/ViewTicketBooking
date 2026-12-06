
public abstract class ViewSeat implements Bookable {

    private String seatNumber;
    private String customerName;
    private String bookingReference;
    private boolean booked;

    public ViewSeat(String seatNumber) {
        this.seatNumber = seatNumber;
        this.customerName = "";
        this.bookingReference = "";
        this.booked = false;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getBookingReference() {
        return bookingReference;
    }

    public boolean isBooked() {
        return booked;
    }

    public abstract double getPrice();

    public abstract String getViewType();

    @Override
    public boolean book(String customerName, String bookingReference) {
        if (booked || customerName == null || customerName.trim().isEmpty()
                || bookingReference == null || bookingReference.trim().isEmpty()) {
            return false;
        }

        this.customerName = customerName;
        this.bookingReference = bookingReference;
        this.booked = true;
        return true;
    }

    @Override
    public boolean cancel(String customerName, String bookingReference) {
        if (!booked || !this.customerName.equalsIgnoreCase(customerName)
                || !this.bookingReference.equals(bookingReference)) {
            return false;
        }

        this.customerName = "";
        this.bookingReference = "";
        this.booked = false;
        return true;
    }

    public void displayInfo() {
        System.out.println(
            seatNumber + " | " + getViewType() +
            " | PHP " + getPrice() +
            " | " + (booked ? "Booked" : "Available")
        );
    }
}
