import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PerishableParcelExpirationTest {

    @Test
    public void testNotExpired() {
        int currentDay = 15;
        PerishableParcel perishableParcel = new PerishableParcel("Молоко", 800, "Владивосток", currentDay, 5);
        assertFalse(perishableParcel.isExpired());
    }

    @Test
    public void testExpired() {
        int currentDay = 15;
        PerishableParcel perishableParcel = new PerishableParcel("Молоко", 800, "Владивосток", currentDay - 6, 5);
        assertTrue(perishableParcel.isExpired());
    }

    @Test
    public void testBoundaryExpired() {
        int currentDay = 15;
        PerishableParcel perishableParcel = new PerishableParcel("Молоко", 800, "Владивосток", currentDay - 5, 5);
        assertTrue(perishableParcel.isExpired());
    }
}
