package Protype_DP;

import lombok.AllArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

//Step 2 create concrete class
@AllArgsConstructor
@Setter
public class BackgroundObject implements GraphicalObject {
    private int x;
    private int y;
    private int width;
    private int height;
    private BackgroundObjectType type;
    //private List<Integer> pixels = new ArrayList<>();
    //Step 2.5 Implement clone method
    @Override
    public BackgroundObject clone() {
        return new BackgroundObject(x,y,width,height,type);
    }
}
