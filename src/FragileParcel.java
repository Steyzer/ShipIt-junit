
public class FragileParcel extends Parcel implements Trackable {

    public FragileParcel(String description, int weight, String  deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public String packageItem() {
        return "Посылка <<" + description + ">> обёрнута в защитную плёнку\n" +
        "Посылка <<" + description + ">> упакована";
    }

    @Override
    public String deliver() {
        return "Посылка <<" + description + ">> доставлена по адресу <<" + deliveryAddress + ">>";
    }

    @Override
    public int calculateDeliveryCost() {
        return weight * 4;
    }
    @Override
    public void reportStatus(String newLocation) {
        System.out.println("Хрупкая посылка <<" + description + ">> изменила местоположение на <<" + newLocation + ">>");
    }

}
