import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {
    private List<T> parcelbox;
    private int maxWeight;
    private int currentWeight = 0;

    public ParcelBox(int maxWeight) {
        this.parcelbox = new ArrayList<>();
        this.maxWeight = maxWeight;
    }

    public void addParcel(T box) {
        if (currentWeight + box.weight <= maxWeight) {
            parcelbox.add(box);
            currentWeight += box.weight;
        } else {
            System.out.println("Превышен максимальный вес коробки. Посылка не добавлена.");
        }
    }

    public List<T> getAllParcels() {
        return new ArrayList<>(parcelbox);
    }
}

