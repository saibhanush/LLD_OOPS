package scaler.Bird.SuperClass;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public abstract class bird {
    //add attributes
    private Double weight;
    private String color;
    private Double size;
    private String beaktype;

    //add behaviours
    public abstract void makeSound();

}
