public abstract class Parcel {

    //краткое описание
    String description;
    //вес
    int weight;
    //адрес места назначения посылки
    String  deliveryAddress;
    //день месяца, в который посылка была отправлена
    int sendDay;

    public Parcel(String description, int weight, String deliveryAddress, int sendDay) {
        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
    }
    //Метод упаковки
    public abstract String packageItem();

    //Метод доставки
    public abstract String deliver();

    //Метод стоимости доставки
    public abstract int calculateDeliveryCost();

}
