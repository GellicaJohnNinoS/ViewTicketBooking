
public abstract class ViewSeat {

    private String seatNumber;
    private String customerName;
    private boolean booked;

    public ViewSeat(String seatNumber) {
        this.seatNumber = seatNumber;
        this.customerName = "";
        this.booked = false;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public boolean isBooked() {
        return booked;
    }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public abstract double getPrice();

    public abstract String getViewType();

    public void displayInfo() {
        System.out.println(
            seatNumber + " | " +
            getViewType() + " | PHP " +
            getPrice() + " | " +
            (booked ? "Booked" : "Available")
        );
    }
}
