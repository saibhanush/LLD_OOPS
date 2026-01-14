package Strategy_DP.models;

import Strategy_DP.interfaces.NavigationStrategy;
//Step 2 create concrete classes
public class CarNavigationStrategy implements NavigationStrategy {
    @Override
    public void navigate(String from , String to) {
        System.out.println("Driving by Car");
    }
}
