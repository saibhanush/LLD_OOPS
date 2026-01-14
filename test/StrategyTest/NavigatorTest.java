package StrategyTest;

import Strategy_DP.Context.Navigator;
import Strategy_DP.models.BikeNavigationStrategy;
import Strategy_DP.models.CarNavigationStrategy;

import org.junit.jupiter.api.Test;

public class NavigatorTest {

   @Test
    public void testCar(){
       Navigator navigator= new Navigator(new CarNavigationStrategy());
        navigator.navigate("null","null");
   }
   @Test
    public void testBike(){
       Navigator navigator = new Navigator(new BikeNavigationStrategy());
       navigator.navigate("null","null");
   }
}
