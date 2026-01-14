package Adapter_DP;

import Adapter_DP.Intefaces.PaymentProvider;
import Adapter_DP.external.RazorPayApi;
import Adapter_DP.external.RazorPayStatus;
import Adapter_DP.models.PaymentRequest;
import Adapter_DP.models.PaymentStatus;

public class RazorPayProvider implements PaymentProvider {
    private RazorPayApi api = new RazorPayApi();
    @Override
    public void createPayment(PaymentRequest request) {
        api.makePayment(request.getEmail(),request.getPhone());

    }

    @Override
    public PaymentStatus verifyStatus(String paymentId) {
        RazorPayStatus status = api.checkStatus(paymentId);
        return toStatus(status);
    }
    private PaymentStatus toStatus(RazorPayStatus status) {
        if(status == RazorPayStatus.SUCCESS) {
            return  PaymentStatus.OK;
        }
        return PaymentStatus.FAILED;
    }
}
