package scaler.Bird.abstractClasses;

import scaler.Bird.SuperClass.bird;

public abstract class Flyablebirds extends bird {
    public Flyablebirds(Double weight, String color, Double size, String beaktype) {
        super(weight, color, size, beaktype);
    }

    public abstract void fly();
}
