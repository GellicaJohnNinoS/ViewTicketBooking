
public class BackViewSeat extends ViewSeat {

    public BackViewSeat(String seatNumber) {
        super(seatNumber);
    }

    @Override
    public double getPrice() {
        return 200.00;
    }

    @Override
    public String getViewType() {
        return "Back View";
    }
}
