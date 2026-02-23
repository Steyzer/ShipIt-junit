import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ParcelBoxTest {

    @Test
    public void testAddParcelWithinWeightLimit() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(2000);
        StandardParcel parcel = new StandardParcel("Шкатулка", 500, "Петрушкино", 1);
        box.addParcel(parcel);
        assertEquals(1, box.getAllParcels().size());
    }

    @Test
    public void testAddParcelExceedsWeightLimit() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(1000);
        StandardParcel parcel1 = new StandardParcel("Коробка", 500, "Ереван", 1);
        StandardParcel parcel2 = new StandardParcel("Ведро", 800, "Ереван", 1);
        box.addParcel(parcel1);
        box.addParcel(parcel2);
        assertEquals(1, box.getAllParcels().size());
    }

    @Test
    public void testBoundaryAddParcel() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(1000);
        StandardParcel parcel1 = new StandardParcel("Коробка", 500, "Ереван", 1);
        StandardParcel parcel2 = new StandardParcel("Коробка", 500, "Ереван", 1);
        box.addParcel(parcel1);
        box.addParcel(parcel2);
        assertEquals(2, box.getAllParcels().size());
    }
}
