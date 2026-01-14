package scaler.Bird.abstractClasses;

import scaler.Bird.SuperClass.bird;

public abstract class Nonflyablebirds extends bird {
    public Nonflyablebirds(Double weight, String color, Double size, String beaktype) {
        super(weight, color, size, beaktype);
    }

    public abstract void walk();
}
