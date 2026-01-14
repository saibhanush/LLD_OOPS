package scaler.Bird.ConcreteClasses;

import scaler.Bird.Interfaces.Flyable;
import scaler.Bird.SuperClass.bird;
import scaler.Bird.abstractClasses.Flyablebirds;
import scaler.Bird.strategies.FlyingBehaivour;
import scaler.Bird.strategies.GliddingBehaviour;

public class parrot extends bird implements Flyable {
    private FlyingBehaivour flyingBehaivour;
    public parrot(Double weight, Double size, String color, String beaktype, FlyingBehaivour behaviour) {
        super(weight , color,size,beaktype);
        this.flyingBehaivour = behaviour;
    }
    @Override
    public void fly() {
        flyingBehaivour.fly();
    }
    @Override
    public void makeSound() {
        System.out.println("parrot is making sound");
    }
}
