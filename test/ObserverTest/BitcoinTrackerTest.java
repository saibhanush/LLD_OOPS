package ObserverTest;

import Observer_DP.models.BitCoin;
import Observer_DP.models.BitcoinTracker;
import Observer_DP.models.EmailService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BitcoinTrackerTest {
    private BitcoinTracker bitcoinTracker;
    @BeforeEach
    public void setup() {
        bitcoinTracker = new BitcoinTracker(BitCoin.builder().value(16000.0).build());
        bitcoinTracker.subscribe(new EmailService());
    }
    @Test
    public void testPriceChange() {
        bitcoinTracker.setPrice(17000.0);

    }
}
