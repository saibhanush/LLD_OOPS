package scaler.Users.Interface_Methods;

public class subStringEncoder extends abstractpswd {
    public subStringEncoder(String publicKey) {
        super(publicKey);
    }
    @Override
    public String encode(String password) {
        return password.substring(0,2)+getPublicKey();
    }

}
