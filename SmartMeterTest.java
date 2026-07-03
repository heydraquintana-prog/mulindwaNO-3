import static org.junit.Assert.*;
import org.junit.Test;

/**
 *
 * @author atwij
 */
public class SmartMeterTest {

    @Test
    public void testLoadTokenReopensValve() {

        SmartMeter meter = new SmartMeter("M01",100);

        meter.recordConsumption(3); // Uses UGX150

        assertFalse(meter.isValveOpen());

        meter.loadToken(500);

        assertTrue(meter.isValveOpen());
    }

    @Test
    public void testConsumptionClosesValve() {

        SmartMeter meter = new SmartMeter("M02",200);

        meter.recordConsumption(5); // Costs UGX250

        assertFalse(meter.isValveOpen());

        assertEquals(0,
                meter.getCreditBalance(),0.01);
    }
}