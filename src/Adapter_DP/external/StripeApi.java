package Adapter_DP.external;

public class StripeApi {
    public void pay(String email){
        System.out.println("making payment with Stripe" );
    }
    public StripeStatus status(String paymentId){
        return StripeStatus.OK;
    }
}
