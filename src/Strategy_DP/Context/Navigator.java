package Strategy_DP.Context;

import Strategy_DP.interfaces.NavigationStrategy;
import lombok.AllArgsConstructor;
//Step 3 - create context class
@AllArgsConstructor
public class Navigator {
     NavigationStrategy strategy;

    public void navigate(String from, String to) {
        strategy.navigate(from, to);
    }
}
