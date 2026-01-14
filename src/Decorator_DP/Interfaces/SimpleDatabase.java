package Decorator_DP.Interfaces;

public class SimpleDatabase implements Database {
    @Override
    public String read() {
        return "Base";
    }

    @Override
    public void write(String value) {
        System.out.println(value);
    }
}
