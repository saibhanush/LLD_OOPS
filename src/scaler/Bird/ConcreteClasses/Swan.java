package scaler.Bird.ConcreteClasses;

import scaler.Bird.Interfaces.Flyable;
import scaler.Bird.Interfaces.Swimmable;
import scaler.Bird.SuperClass.bird;

public class Swan extends bird implements Flyable, Swimmable {
    public Swan(Double weight, String color, Double size, String beaktype) {
        super(weight, color, size, beaktype);
    }

    @Override
    public void fly() {
        System.out.println("Flying  like a Swan ");
    }

    @Override
    public void swim() {
        System.out.println("Swimming  like a Swan ");

    }

    @Override
    public void makeSound() {
        System.out.println("Making sound like a Swan ");

    }
}
