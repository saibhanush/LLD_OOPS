package Adapter_DP.models;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class PaymentRequest {
    private String email;
    private String phone;
    private String name;
}
