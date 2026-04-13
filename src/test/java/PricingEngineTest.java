import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PricingEngineTest {

    @Test
    public void testNoDiscountNoTax() {
        assertEquals(1000.0, PricingEngineApp.calculateFinalPrice(1000, 0, 0));
    }

    @Test
    public void testDiscountOnly() {
        assertEquals(900.0, PricingEngineApp.calculateFinalPrice(1000, 10, 0));
    }

    @Test
    public void testTaxOnly() {
        assertEquals(1050.0, PricingEngineApp.calculateFinalPrice(1000, 0, 5));
    }

    @Test
    public void testDiscountAndTax() {
        assertEquals(945.0, PricingEngineApp.calculateFinalPrice(1000, 10, 5));
    }
}