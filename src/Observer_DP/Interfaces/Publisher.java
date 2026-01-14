package Observer_DP.Interfaces;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

//Step 1 create Object of interest
@AllArgsConstructor
@NoArgsConstructor
public abstract class Publisher {
    private List<Observer> observers= new ArrayList<>();
    public  void publish(){
        observers.forEach(Observer::consume);
    }
    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    public void subscribe(Observer observer) {
        observers.add(observer);

    }


}
