
public class MiddleViewSeat extends ViewSeat {

    public MiddleViewSeat(String seatNumber) {
        super(seatNumber);
    }

    @Override
    public double getPrice() {
        return 350.00;
    }

    @Override
    public String getViewType() {
        return "Middle View";
    }
}
