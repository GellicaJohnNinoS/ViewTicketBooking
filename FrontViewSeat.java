
public class FrontViewSeat extends ViewSeat {

    public FrontViewSeat(String seatNumber) {
        super(seatNumber);
    }

    @Override
    public double getPrice() {
        return 500.00;
    }

    @Override
    public String getViewType() {
        return "Front View";
    }
}
