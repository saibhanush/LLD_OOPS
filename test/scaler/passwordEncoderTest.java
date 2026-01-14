package scaler;
import org.junit.jupiter.api.Test;
import scaler.Users.Interface_Methods.passwordEncoder;
import scaler.Users.Interface_Methods.reverseEncoder;

public class passwordEncoderTest {
    @Test
    public void encoderr(){
        passwordEncoder encoder = new reverseEncoder();
        String encoded = encoder.encode("samasm");
        assert(encoded.equals("samasm"));
    }
}

