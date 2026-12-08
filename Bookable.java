public interface Bookable {

    boolean book(String customerName, String bookingReference);

    boolean cancel(String customerName, String bookingReference);
}