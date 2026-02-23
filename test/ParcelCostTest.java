import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;



public class ParcelCostTest {

    @Test
    public void testStandardParcelCost() {
        StandardParcel standardParcel = new StandardParcel("Шкатулка", 500, "Иваново", 1);
        assertEquals(1000, standardParcel.calculateDeliveryCost());
    }

    @Test
    public void testFragileParcelCost() {
        FragileParcel fragileParcel = new FragileParcel("Банка", 300, "Кинешма", 2);
        assertEquals(1200, fragileParcel.calculateDeliveryCost());
    }

    @Test
    public void testPerishableParcelCost() {
        PerishableParcel perishableParcel = new PerishableParcel("Молоко", 800, "Фурманов", 3, 2);
        assertEquals(2400, perishableParcel.calculateDeliveryCost());
    }
}