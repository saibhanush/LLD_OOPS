package Adapter_DP.Intefaces;

import Adapter_DP.models.PaymentRequest;
import Adapter_DP.models.PaymentStatus;

//Step 2 create adapter interface
public interface PaymentProvider {
        public void createPayment(PaymentRequest request);
        public PaymentStatus verifyStatus(String paymentId);
}
