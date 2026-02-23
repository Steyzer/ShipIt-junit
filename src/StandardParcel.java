public class StandardParcel extends Parcel {


    public StandardParcel(String description, int weight, String  deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public String packageItem() {
        return "Посылка <<" + description + ">> упакована";
    }

    @Override
    public String deliver() {
        return "Посылка <<" + description + ">> доставлена по адресу " + deliveryAddress;
    }

    @Override
    public int calculateDeliveryCost() {
    return weight * 2;
    }
}
