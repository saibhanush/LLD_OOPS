package Decorator_DP.CocreteDecorators;
import Decorator_DP.Interfaces.Database;
//step 4 create concrete decorator class
public class EncryptionDecorator implements Database {
        private Database database;
    @Override
    public String read() {
        String value = database.read();
        return decrypt(value);
    }
    private  String decrypt(String value) {
        return value +"-Decrypted";
    }

    @Override
    public void write(String value) {
            String encrypted =encrypt(value);
            database.write(encrypted);
    }
    private String encrypt(String value) {
        return "Encrypted";
    }
}
