package Strategy_DP.models;

import Strategy_DP.interfaces.NavigationStrategy;

public class BikeNavigationStrategy implements NavigationStrategy {
    @Override
    public void navigate(String from , String to) {
        System.out.println("Driving by Bike");
    }
}
