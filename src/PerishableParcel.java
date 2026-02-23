import java.time.LocalDate;

public class PerishableParcel extends Parcel {

    //срок в днях, за который посылка не испортится
    int timeToLive;

    public PerishableParcel(String description, int weight, String deliveryAddress, int sendDay, int timeToLive) {
        super(description, weight, deliveryAddress, sendDay);
        this.timeToLive = timeToLive;
    }

    public boolean isExpired() {
        int currentDay = LocalDate.now().getDayOfMonth();
        return sendDay + timeToLive < currentDay;
    }

    @Override
    public String packageItem() {
        int currentDay = LocalDate.now().getDayOfMonth();
        if (!isExpired()) {
            return "Посылка <<" + description + currentDay + ">> упакована!";
        } else {
            return "Посылка <<" + description + ">> испорчена!";
    }
}

    @Override
    public String deliver() {
        if (!isExpired()) {
            return "Посылка <<" + description + ">> доставлена по адресу " + deliveryAddress + ">>";
        } else {
            return "Посылка <<" + description + ">> не доставлена!";
        }
        }

    @Override
    public int calculateDeliveryCost() {
        return weight * 3;
    }
}
