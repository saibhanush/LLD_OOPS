package Adapter_DP;

import Adapter_DP.Intefaces.PaymentProvider;
import Adapter_DP.external.RazorPayStatus;
import Adapter_DP.external.StripeApi;
import Adapter_DP.external.StripeStatus;
import Adapter_DP.models.PaymentRequest;
import Adapter_DP.models.PaymentStatus;

public class StripeProvider implements PaymentProvider {
    private StripeApi api = new StripeApi();



    @Override
    public void createPayment(PaymentRequest request) {
        api.pay(request.getEmail());

    }

    @Override
    public PaymentStatus verifyStatus(String paymentId) {
        StripeStatus status = api.status(paymentId);
        return toStatus(status);
    }
    private PaymentStatus toStatus(StripeStatus status) {
        if(status == StripeStatus.OK) {
            return  PaymentStatus.OK;
        }
        return PaymentStatus.FAILED;
    }
}
