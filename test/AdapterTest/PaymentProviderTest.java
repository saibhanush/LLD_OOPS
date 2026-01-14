package AdapterTest;

import Adapter_DP.Intefaces.PaymentProvider;
import Adapter_DP.RazorPayProvider;
import Adapter_DP.models.PaymentRequest;
import Adapter_DP.models.PaymentStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PaymentProviderTest {
    private PaymentProvider provider;
    @BeforeEach
    public void setUp()
    {
        provider = new RazorPayProvider();
    }
    @Test
    public void createPayment()
    {
        assertTrue(provider instanceof PaymentProvider);
        provider.createPayment(PaymentRequest.builder().email("test@xyz").build());
    }
    @Test
    public void testStatus()
    {
        PaymentStatus status = provider.verifyStatus("test");
        assertEquals(PaymentStatus.OK, status);
    }
}
