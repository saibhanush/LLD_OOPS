package Adapter_DP.external;
//Step 1 incompatible Interfaces
public class RazorPayApi {
    public void makePayment(String email,String phone){
        System.out.println("making payment with RazorPay" );
    }
    public RazorPayStatus checkStatus(String paymentId) {
        return RazorPayStatus.SUCCESS;
    }
}
