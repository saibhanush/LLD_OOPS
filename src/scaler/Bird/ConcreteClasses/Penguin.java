package scaler.Bird.ConcreteClasses;

import scaler.Bird.Interfaces.Swimmable;
import scaler.Bird.SuperClass.bird;

public class Penguin extends bird implements Swimmable {
    public Penguin(Double weight, String color, Double size, String beaktype) {super (weight, color, size, beaktype);}


    @Override
    public void makeSound() {
        System.out.println("Makes sound like a penguin ");
    }

    @Override
    public void swim() {
        System.out.println("Swimming  like a penguin ");

    }
}
