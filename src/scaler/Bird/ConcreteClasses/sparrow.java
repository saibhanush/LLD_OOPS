package scaler.Bird.ConcreteClasses;

import scaler.Bird.Interfaces.Flyable;
import scaler.Bird.SuperClass.bird;
import scaler.Bird.abstractClasses.Flyablebirds;

public class sparrow extends bird implements Flyable {
    public sparrow(Double weight,Double size, String color, String beaktype) {
        super(weight , color,size,beaktype);
    }
    @Override
    public void fly() {
        System.out.println("sparrow is flying");
    }
    @Override
    public void makeSound() {
        System.out.println("sparrow is making sound");
    }
}
