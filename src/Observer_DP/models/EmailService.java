package Observer_DP.models;

import Observer_DP.Interfaces.Observer;

public class EmailService implements Observer {
    @Override
    public void consume() {
        System.out.println("Email is sent");

    }
}
